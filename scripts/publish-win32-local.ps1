param(
    [string]$Version = '1.0.0-kadre-win32-primitives-local-SNAPSHOT',
    [string]$BuildVersion = '1.0.0-SNAPSHOT'
)
$ErrorActionPreference = 'Stop'
if ($Version -notmatch '^[A-Za-z0-9.-]+-local-SNAPSHOT$') {
    throw 'Use a distinct -local-SNAPSHOT version for JVM-only local artifacts.'
}
$repo = Split-Path $PSScriptRoot -Parent
$wrapper = Join-Path $repo 'gradlew.bat'
$catalog = Join-Path $repo 'gradle/libs.versions.toml'
$kotlinVersion = (Select-String -Path $catalog -Pattern '^kotlin\s*=\s*"([^"]+)"').Matches.Groups[1].Value
if ([string]::IsNullOrWhiteSpace($kotlinVersion)) {
    throw "Unable to read the Kotlin version from $catalog"
}
Push-Location $repo
try {
    # The local coordinate is a test alias. Keep the runtime VERSION contract
    # on the normal build version and publish exactly the jars tested below.
    & $wrapper :kffi:jvmTest :kffi-win32:jvmTest :kffi:jvmJar :kffi-win32:jvmJar :kffi-win32:nativeTestSupportJar "-PreleaseVersion=$BuildVersion" --configure-on-demand --console=plain
    if ($LASTEXITCODE -ne 0) { throw 'JVM build failed' }
    # Full KMP publication resolves Android/NDK and Dokka. This isolated Maven build
    # publishes the tested JVM jars and POM aliases only; it is not a release gate.
    $staging = Join-Path $repo 'build/win32-local-publication'
    New-Item -ItemType Directory -Force $staging | Out-Null
    Set-Content (Join-Path $staging 'settings.gradle') "rootProject.name = 'win32-local-publication'"
    $publishBuild = @'
plugins { id 'maven-publish' }
def localVersion = providers.gradleProperty('localVersion').get()
def buildVersion = providers.gradleProperty('buildVersion').get()
def kotlinVersion = providers.gradleProperty('kotlinVersion').get()
def sourceRepo = file(providers.gradleProperty('sourceRepo').get())
publishing {
    publications {
        ['kffi', 'kffi-win32'].each { module ->
            // Kalligraphie coordinate normalization: the group carries the project,
            // the artifactId drops the kffi- prefix (module dirs/jars keep their names).
            // Keep this name distinct from MavenPublication.artifact(File).
            def artifactBase = module.startsWith('kffi-') ? module.substring('kffi-'.length()) : module
            create(module.replace('-', '') + 'Jvm', MavenPublication) {
                groupId = 'org.graphiks.kffi'
                artifactId = artifactBase + '-jvm'
                version = localVersion
                artifact(new File(sourceRepo, "${module}/build/libs/${module}-jvm-${buildVersion}.jar"))
                if (module == 'kffi-win32') {
                    artifact(new File(sourceRepo, "${module}/build/libs/${module}-${buildVersion}-native-test-support.jar")) {
                        classifier = 'native-test-support'
                    }
                }
                pom.withXml {
                    def dependencies = asNode().appendNode('dependencies')
                    if (module == 'kffi-win32') {
                        def core = dependencies.appendNode('dependency')
                        core.appendNode('groupId', 'org.graphiks.kffi')
                        core.appendNode('artifactId', 'kffi-jvm')
                        core.appendNode('version', localVersion)
                        core.appendNode('scope', 'compile')
                    }
                    def stdlib = dependencies.appendNode('dependency')
                    stdlib.appendNode('groupId', 'org.jetbrains.kotlin')
                    stdlib.appendNode('artifactId', 'kotlin-stdlib')
                    stdlib.appendNode('version', kotlinVersion)
                    stdlib.appendNode('scope', 'compile')
                }
            }
            create(module.replace('-', '') + 'Alias', MavenPublication) {
                groupId = 'org.graphiks.kffi'
                artifactId = artifactBase
                version = localVersion
                pom.packaging = 'pom'
                pom.withXml {
                    def dependency = asNode().appendNode('dependencies').appendNode('dependency')
                    dependency.appendNode('groupId', 'org.graphiks.kffi')
                    dependency.appendNode('artifactId', "${artifactBase}-jvm")
                    dependency.appendNode('version', localVersion)
                    dependency.appendNode('scope', 'compile')
                }
            }
        }
    }
}
'@
    Set-Content (Join-Path $staging 'build.gradle') $publishBuild
    & $wrapper -p $staging publishToMavenLocal "-PlocalVersion=$Version" "-PbuildVersion=$BuildVersion" "-PkotlinVersion=$kotlinVersion" "-PsourceRepo=$repo" --console=plain
    if ($LASTEXITCODE -ne 0) { throw 'Maven local publication failed' }
} finally { Pop-Location }
