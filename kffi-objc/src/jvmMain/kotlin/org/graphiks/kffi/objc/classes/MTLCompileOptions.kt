@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLCompileOptions
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLCompileOptions(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLCompileOptions") } }

    }

    // @property preprocessorMacros
    /** @return NSDictionary<NSString *,NSObject *> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun preprocessorMacros(): MemorySegment {
        val sel = ObjCRuntime.sel("preprocessorMacros")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setPreprocessorMacros(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setPreprocessorMacros:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fastMathEnabled
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 18, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use mathMode instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 15, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use mathMode instead")
    open fun fastMathEnabled(): Boolean {
        val sel = ObjCRuntime.sel("fastMathEnabled")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 18, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use mathMode instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 15, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use mathMode instead")
    open fun setFastMathEnabled(value: Boolean) {
        val sel = ObjCRuntime.sel("setFastMathEnabled:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property mathMode
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun mathMode(): MTLMathMode {
        val sel = ObjCRuntime.sel("mathMode")
        return MTLMathMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun setMathMode(value: MTLMathMode) {
        val sel = ObjCRuntime.sel("setMathMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property mathFloatingPointFunctions
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun mathFloatingPointFunctions(): MTLMathFloatingPointFunctions {
        val sel = ObjCRuntime.sel("mathFloatingPointFunctions")
        return MTLMathFloatingPointFunctions(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun setMathFloatingPointFunctions(value: MTLMathFloatingPointFunctions) {
        val sel = ObjCRuntime.sel("setMathFloatingPointFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property languageVersion
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun languageVersion(): MTLLanguageVersion {
        val sel = ObjCRuntime.sel("languageVersion")
        return MTLLanguageVersion(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setLanguageVersion(value: MTLLanguageVersion) {
        val sel = ObjCRuntime.sel("setLanguageVersion:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property libraryType
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun libraryType(): MTLLibraryType {
        val sel = ObjCRuntime.sel("libraryType")
        return MTLLibraryType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setLibraryType(value: MTLLibraryType) {
        val sel = ObjCRuntime.sel("setLibraryType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property installName
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun installName(): MemorySegment {
        val sel = ObjCRuntime.sel("installName")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstallName(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setInstallName:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    /** Convenience overload — returns Kotlin [String] by converting the NSString via UTF8String. */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun installNameAsString(): String = ObjCRuntime.toJavaString(installName())

    /** Convenience overload — accepts Kotlin [String] for the NSString property. */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstallName(value: String) = setInstallName(ObjCRuntime.newNSString(Arena.global(), value))

    // @property libraries
    /** @return NSArray<id<MTLDynamicLibrary>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun libraries(): MemorySegment {
        val sel = ObjCRuntime.sel("libraries")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setLibraries(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setLibraries:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property preserveInvariance
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun preserveInvariance(): Boolean {
        val sel = ObjCRuntime.sel("preserveInvariance")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setPreserveInvariance(value: Boolean) {
        val sel = ObjCRuntime.sel("setPreserveInvariance:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property optimizationLevel
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    open fun optimizationLevel(): MTLLibraryOptimizationLevel {
        val sel = ObjCRuntime.sel("optimizationLevel")
        return MTLLibraryOptimizationLevel(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    open fun setOptimizationLevel(value: MTLLibraryOptimizationLevel) {
        val sel = ObjCRuntime.sel("setOptimizationLevel:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property compileSymbolVisibility
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    open fun compileSymbolVisibility(): MTLCompileSymbolVisibility {
        val sel = ObjCRuntime.sel("compileSymbolVisibility")
        return MTLCompileSymbolVisibility(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    open fun setCompileSymbolVisibility(value: MTLCompileSymbolVisibility) {
        val sel = ObjCRuntime.sel("setCompileSymbolVisibility:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property allowReferencingUndefinedSymbols
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    open fun allowReferencingUndefinedSymbols(): Boolean {
        val sel = ObjCRuntime.sel("allowReferencingUndefinedSymbols")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    open fun setAllowReferencingUndefinedSymbols(value: Boolean) {
        val sel = ObjCRuntime.sel("setAllowReferencingUndefinedSymbols:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxTotalThreadsPerThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    open fun maxTotalThreadsPerThreadgroup(): Long {
        val sel = ObjCRuntime.sel("maxTotalThreadsPerThreadgroup")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    open fun setMaxTotalThreadsPerThreadgroup(value: Long) {
        val sel = ObjCRuntime.sel("setMaxTotalThreadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property requiredThreadsPerThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun requiredThreadsPerThreadgroup(): MTLSize {
        val sel = ObjCRuntime.sel("requiredThreadsPerThreadgroup")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRequiredThreadsPerThreadgroup(value: MTLSize) {
        val sel = ObjCRuntime.sel("setRequiredThreadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTLSize.layout))
    }

    // @property enableLogging
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun enableLogging(): Boolean {
        val sel = ObjCRuntime.sel("enableLogging")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun setEnableLogging(value: Boolean) {
        val sel = ObjCRuntime.sel("setEnableLogging:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property floatingPointConversionRoundingMode
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun floatingPointConversionRoundingMode(): MTLFloatingPointConversionRoundingMode {
        val sel = ObjCRuntime.sel("floatingPointConversionRoundingMode")
        return MTLFloatingPointConversionRoundingMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun setFloatingPointConversionRoundingMode(value: MTLFloatingPointConversionRoundingMode) {
        val sel = ObjCRuntime.sel("setFloatingPointConversionRoundingMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLCompileOptions.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
