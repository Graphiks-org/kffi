# kffi-wayland core gaps Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Répare `WaylandDataOffer.receive` (clipboard/DnD en lecture) et ajoute le diagnostic display (`checkError`) et l'introspection proxy (`proxyObjectId`/`proxyClassName`).

**Architecture:** Strictement additif dans le module `kffi-wayland`. Le fix `receive` passe par le vrai chemin Wayland : `pipe2` → marshal `wl_data_offer.receive(mime, writeFd)` via le handle existant `wlDataOfferReceive` → fermer `writeFd`, retourner `readFd`. Le diagnostic et l'introspection sont des downcalls simples exposés par des fonctions Kotlin minces.

**Tech Stack:** Kotlin/JVM, Java FFM (Panama), `libwayland-client.so.0` via downcalls fixed-arity sur `wl_proxy_marshal_flags` (pattern établi du module), tests d'intégration child-process avec marqueurs `PHASE` assertés sur le wire log du runner compositor.

**Spec:** `docs/superpowers/specs/2026-12-31-wayland-core-gaps-design.md`

## Global Constraints

- JDK 25 bytecode/runtime (README du module) — ne pas baisser.
- Aucune régénération de code : pipeline `scripts/gen-kffi-wayland.sh` et `generated/` intacts.
- API strictement additive ; une seule queue d'événements (défaut) ; aucune façade de protocole nouvelle.
- Style du module : `MethodHandle?` résolus en `by lazy`, dégradation silencieuse (`-1`/`null`) si le symbole manque, jamais d'exception sur symbole absent.
- Tests d'intégration : marqueurs `PHASE <name>` sur stdout, style `WaylandShmRetireWireProbe`.
- Commits au format dépôt : `fix(kffi-wayland): ...` / `feat(kffi-wayland): ...`.

## Review Focus

1. **Ownership du fd** : `receive()` retourne un fd que l'appelant possède (lit puis ferme) ; deux appels = deux pipes indépendants, aucun close intérieur du `readFd`. → Testé Task 1 (deux `receive`, lecture des deux).
2. **Fuite du write-end** : la lecture ne voit EOF après le payload que si `receive()` a fermé son `writeFd`. Un write-end qui fuite = lecture qui pend. → Testé Task 1 (assert EOF).
3. **Natif indisponible** (`KFFI_WAYLAND_DISABLE_NATIVE=1`) : `receive()` → `-1` avec warning une seule fois, jamais de crash. → Pas de test possible sans natif (connect échoue) ; épinglé par la branche warn-once de Task 1, à vérifier à la revue.
4. **`checkError()` sur display sain** doit retourner `null` sans exception, y compris si un handle manque. → Testé Task 2.
5. **Chaîne empruntée** : `wl_proxy_get_class` retourne un pointeur possédé par libwayland — copier immédiatement (`getString`), jamais stocker ; `proxyObjectId` ne mute pas l'état du proxy. → Testé Task 3 (double appel, stable).

---

### Task 1: Fix `WaylandDataOffer.receive` + pont public `offerFor`

**Files:**
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandDataDevice.kt` (classe `WaylandDataOffer` lignes 50-147, `object DataAccess` lignes 241-254, classe `WaylandDataDevice` lignes 149-238)
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/Wayland_h.kt:356-366` (suppression `wlProxyReceiveFd`)
- Create: `kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveWireProbe.kt`
- Create: `kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveIntegrationTest.kt`

**Interfaces:**
- Consumes: `nativePipe2` (`Wayland_h.kt:983`, `(pipefd*, flags) -> int`), `O_CLOEXEC` (`:991`), `nativeClose` (`:823`), `nativeRead` (`:805`), `nativeWrite` (`:814`), `wlDataOfferReceive` (`:959`, descripteur `void(proxy, opcode, iface, version, flags, string, fd)`), `WL_DATA_OFFER_RECEIVE = 1` (`WaylandProtocolConstants.kt:587`), `wlProxyMarshalNewId`/`wlProxyMarshalFlagsString`/`wlProxyMarshalArrayFlags`, `wl_data_source_interface` (`:1046`), `client.bindGlobal(name, maxVersion)` (internal, accessible depuis jvmTest du module), `client.bindSeat(name: Int): WaylandSeat?`, `client.createDataDevice(seat): WaylandDataDevice?`, `WaylandDataDeviceEvent.offerProxy: MemorySegment`.
- Produces: `WaylandDataOffer.receive(mime: String): Int` — même signature, sémantique corrigée (fd lisible propriété de l'appelant, `-1` si handle natif manque) ; `WaylandDataDevice.offerFor(event: WaylandDataDeviceEvent): WaylandDataOffer` (public, nouveau) ; probe avec séquence wire `"data-offer-receive"`.

- [ ] **Step 1: Écrire le probe rouge `WaylandDataReceiveWireProbe.kt`**

Object main avec une séquence `"data-offer-receive"` (motif `WaylandFractionalScaleWireProbe.kt` : `phase(name)` affiche `PHASE <name>`). La séquence :

1. `connect()` → `bindSeat(seatName)` → `createDataDevice(seat)` (null ⇒ échec avec message clair).
2. Manager brut : `client.bindGlobal("wl_data_device_manager", maxVersion = 3)` ; `wl_data_source` via `wlProxyMarshalNewId.invoke(managerProxy, 1, wlDataSourceInterface, 1, 0, MemorySegment.NULL)`.
3. Écouteur `send` sur la source : struct listener 1 slot, stub upcall `(MemorySegment, MemorySegment, MemorySegment, Int)` qui écrit `"clipboard-payload"` dans le fd reçu via `nativeWrite` puis `nativeClose(fd)` (motif stub : `WaylandDataDevice.installListener`, lignes 129-146).
4. `offer("text/plain")` sur la source via `wlProxyMarshalFlagsString.invoke(source, 1, NULL, 1, 0, mimePtr)`.
5. `set_selection(source, 0)` sur le device via `wlProxyMarshalArrayFlags` et tableau d'arguments `[source, uint 0]` (motif `WaylandClient.createDataDevice`, lignes 184-192).
6. Listener device (`device.addListener`) → premier événement `Kind.Selection` : mémoriser `event.offerProxy`, `phase("selection-seen")`.
7. `device.offerFor(event).receive("text/plain")` → `readFd` ; appeler une **deuxième** fois `receive` sur la même offre → `readFd2` ; `phase("receive-done")`.
8. `client.roundtrip()` (le compositeur relaie vers notre source → upcall `send` écrit le payload).
9. Lire `readFd` **jusqu'à EOF** avec `nativeRead` : `check(contenu == "clipboard-payload") { ... }` ; même check sur `readFd2` (il doit aussi finir par EOF — le payload n'arrive qu'une fois, la 2e lecture attend EOF après fermeture du send, ou au minimum EOF sans payload si le compositeur ignore le 2e receive ; assert : EOF atteint) ; puis `nativeClose` des deux readFd ; `phase("payload-read")` ; `phase("client-close")` ; `client.close()` ; `phase("client-closed")`.

- [ ] **Step 2: Écrire le test d'intégration rouge `WaylandDataReceiveIntegrationTest.kt`**

Cloner la mécanique de spawn et d'assertion de `WaylandShmRetireIntegrationTest.kt` (assumes `WAYLAND_DISPLAY`/`XDG_RUNTIME_DIR` lignes 106-110, propriétés `kffi.wayland.testClasspath`/`kffi.wayland.defaultArtifactDir` lignes 123-124, assertions de marqueurs `PHASE`). Le test lance la séquence `data-offer-receive` et asserte l'ordre : `selection-seen` < `receive-done` < `payload-read` < `client-closed`, plus la présence du payload dans la sortie du probe si elle est capturée.

- [ ] **Step 3: Vérifier la compilation du test**

Run: `./gradlew :kffi-wayland:compileTestKotlin`
Expected: BUILD SUCCESSFUL (le probe compile ; `offerFor` n'existe pas encore ⇒ si échec de compilation, c'est le seul motif).

- [ ] **Step 4: Exécuter le test pour vérifier qu'il est rouge**

Run: `scripts/run-wayland-integration.sh`
Expected: la nouvelle classe de test ÉCHOUE (aujourd'hui `receive()` retourne `-1` : `receive-done` jamais atteint ou EOF non atteint). Les autres tests restent verts.

- [ ] **Step 5: Implémenter le fix**

Dans `WaylandDataDevice.kt` :

1. `DataAccess` : remplacer `receiveFdHandle()` par
   `fun receiveMarshalHandle(): java.lang.invoke.MethodHandle? = org.graphiks.kffi.wayland.wlDataOfferReceive`
2. `WaylandDataOffer.receive(mime: String): Int` réécrit :
   - `marshal = DataAccess.receiveMarshalHandle()`, `pipe = nativePipe2`, `close = nativeClose` ; si l'un manque → warn une fois (AtomicBoolean compagnon, message `"kffi: wl_data_offer receive unavailable"`, style `CachedGlobalManager`) puis `-1`.
   - `Arena.ofConfined()` : allouer 2 `JAVA_INT` pour les fds ; `pipe.invoke(fds, O_CLOEXEC) != 0` → `-1` ; lire `readFd` (offset 0), `writeFd` (offset 4).
   - `marshal.invoke(proxy, WL_DATA_OFFER_RECEIVE, MemorySegment.NULL, 1, 0, mimePointer, writeFd)` (allocation du mime dans la même confined arena, motif `accept` lignes 75-81).
   - `close.invoke(writeFd)` ; retourner `readFd` (caller-owned, jamais fermé ici).
3. `WaylandDataDevice.offerFor(event: WaylandDataDeviceEvent): WaylandDataOffer` — public, construit `WaylandDataOffer(event.offerProxy, arena, lock)`.
4. Dans `Wayland_h.kt` : supprimer `wlProxyReceiveFd` (lignes 356-366) — plus aucune référence.

- [ ] **Step 6: Exécuter le test pour vérifier qu'il est vert**

Run: `scripts/run-wayland-integration.sh`
Expected: la classe de test PASSE (EOF atteint ⇒ le write-end est bien fermé) ; suite entière verte.

- [ ] **Step 7: Vérifier la compilation locale hors compositor**

Run: `./gradlew :kffi-wayland:compileKotlin :kffi-wayland:compileTestKotlin`
Expected: BUILD SUCCESSFUL.

- [ ] **Step 8: Commit**

```bash
git add kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandDataDevice.kt kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/Wayland_h.kt kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveWireProbe.kt kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveIntegrationTest.kt
git commit -m "fix(kffi-wayland): read data-offer payloads through pipe2 + wl_data_offer.receive"
```

### Task 2: Diagnostic display — `checkError()`

**Files:**
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/Wayland_h.kt` (deux downcalls, à placer près des autres `wlDisplay*` lignes 95-181)
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandClient.kt` (classe scellée + méthode publique, près de `hasError()` ligne 464)
- Test: dans `WaylandDataReceiveIntegrationTest.kt` (Task 1) — nouvelle séquence `"display-diagnostics"` dans `WaylandDataReceiveWireProbe.kt`

**Interfaces:**
- Consumes: `wl_display_get_error`, `wl_display_get_protocol_error` (symboles exportés `libwayland-client.so.0.23.1`), champ privé `display` et `errorSeen` de `WaylandClient`.
- Produces: sealed class `WaylandDisplayError` avec `Local(code: Int)` et `Protocol(code: Int, interfaceName: String?, requestId: UInt?, message: String?)` (package `org.graphiks.kffi.wayland.managed`) ; `WaylandClient.checkError(): WaylandDisplayError?` — `null` si sain ou si un handle manque.

- [ ] **Step 1: Écrire le test rouge**

Séquence `"display-diagnostics"` dans le probe : connect → `check(client.checkError() == null)` (display sain) → `proxyObjectId`/`proxyClassName` y sont **absents** à ce stade (Task 3 les ajoute) → phase `diagnostics-ok`, close, `client-closed`. Le test d'intégration lance la séquence et asserte `diagnostics-ok` avant `client-closed`.

Run: `./gradlew :kffi-wayland:compileTestKotlin`
Expected: FAIL — `checkError` introuvable.

- [ ] **Step 2: Implémenter les downcalls**

Dans `Wayland_h.kt` :

```kotlin
val wlDisplayGetError: MethodHandle?   // (ADDRESS display) -> JAVA_INT
val wlDisplayGetProtocolError: MethodHandle? // (ADDRESS, ADDRESS iface*, ADDRESS id*, ADDRESS msg*) -> JAVA_INT
```

- [ ] **Step 3: Implémenter `checkError()`**

Dans `WaylandClient.kt`, après `hasError()` : si `!errorSeen.get()` → `null` ; sinon `wl_display_get_error` via confined arena pour les trois sortants de `get_protocol_error` ; code protocol ≠ 0 → `Protocol(code, interfaceName = getString si non-null, requestId = id.toUInt(), message = getString si non-null)` ; sinon `Local(localCode)`. Chaînes décodées immédiatement, segments jamais stockés.

- [ ] **Step 4: Exécuter via le runner**

Run: `scripts/run-wayland-integration.sh`
Expected: séquence `display-diagnostics` PASSE.

- [ ] **Step 5: Commit**

```bash
git add kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/Wayland_h.kt kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandClient.kt kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveWireProbe.kt kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveIntegrationTest.kt
git commit -m "feat(kffi-wayland): expose display error diagnostics via checkError"
```

### Task 3: Introspection proxy — `proxyObjectId` / `proxyClassName`

**Files:**
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/Wayland_h.kt` (deux downcalls, près des autres `wlProxy*` lignes 58-61)
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandProxyLifecycle.kt` (fonctions top-level publiques après l'object)
- Test: séquence `"display-diagnostics"` du Task 2, étendue

**Interfaces:**
- Consumes: `wl_proxy_get_id`, `wl_proxy_get_class` (symboles exportés), `WaylandSeat.rawProxy`.
- Produces: `proxyObjectId(proxy: MemorySegment): UInt?` et `proxyClassName(proxy: MemorySegment): String?` — top-level, package `org.graphiks.kffi.wayland.managed`, `null` si handle manque ou pointeur nul.

- [ ] **Step 1: Étendre le test rouge**

Dans la séquence `display-diagnostics` : `val id1 = proxyObjectId(seat.rawProxy)` ; `check(id1 != null && id1 > 0u)` ; `check(proxyObjectId(seat.rawProxy) == id1)` (stable) ; `check(proxyClassName(seat.rawProxy) == "wl_seat")` ; phase `introspection-ok`. Le test d'intégration asserte le nouveau marqueur.

Run: `./gradlew :kffi-wayland:compileTestKotlin`
Expected: FAIL — `proxyObjectId` introuvable.

- [ ] **Step 2: Implémenter downcalls + helpers**

`Wayland_h.kt` : `wlProxyGetId` — `(ADDRESS proxy) -> JAVA_INT` (ids clients < 0xff000000, tenus dans un Int) ; `wlProxyGetClass` — `(ADDRESS) -> ADDRESS`.
`WaylandProxyLifecycle.kt` : deux fonctions top-level avec copie immédiate de la chaîne (`getString(0)`), `null` sur pointeur nul ou handle manquant.

- [ ] **Step 3: Exécuter via le runner**

Run: `scripts/run-wayland-integration.sh`
Expected: séquence `display-diagnostics` PASSE avec les trois asserts d'introspection.

- [ ] **Step 4: Commit**

```bash
git add kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/Wayland_h.kt kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandProxyLifecycle.kt kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveWireProbe.kt kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDataReceiveIntegrationTest.kt
git commit -m "feat(kffi-wayland): add proxy introspection helpers proxyObjectId/proxyClassName"
```

### Task 4: CHANGELOG + vérification locale finale

**Files:**
- Modify: `CHANGELOG.md` (racine — suivre le format des entrées existantes)

**Interfaces:**
- Consumes: tout ce qui précède.
- Produces: entrée de changelog couvrant fix `receive`, `checkError`, `proxyObjectId`/`proxyClassName`, `offerFor`.

- [ ] **Step 1: Ajouter l'entrée CHANGELOG.md** — une entrée par fait, style des entrées voisines (scope `kffi-wayland`).

- [ ] **Step 2: Compilation complète du module + tests non-intégration**

Run: `./gradlew :kffi-wayland:compileKotlin :kffi-wayland:compileTestKotlin :kffi-wayland:jvmTest`
Expected: BUILD SUCCESSFUL ; les tests d'intégration sont skippés hors compositor (assumes `WAYLAND_DISPLAY`) — le comportement complet vient d'être validé par le runner en Tasks 1-3.

- [ ] **Step 3: Commit**

```bash
git add CHANGELOG.md
git commit -m "chore(kffi-wayland): changelog for data-offer receive fix and core diagnostics"
```

---

## Écart design → plan

Le design prévoyait un nouveau handle `wlProxyMarshalFlagsStringFd` ; le repérage a montré que `wlDataOfferReceive` (`Wayland_h.kt:959`) existe déjà avec exactement ce descripteur — le plan l'utilise et le design a été mis à jour en conséquence. Le plan ajoute aussi `WaylandDataDevice.offerFor`, nécessaire car le constructeur de `WaylandDataOffer` est `internal` et jamais appelé : sans ce pont, `receive()` est inatteignable depuis l'API publique.
