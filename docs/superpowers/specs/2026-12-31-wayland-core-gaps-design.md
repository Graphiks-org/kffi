# Design — kffi-wayland : fix `receive` + diagnostic core

Date : 2026-12-31 · Branche : `fix/wayland-core-gaps` · Périmètre retenu : B (fix + diagnostic core)

## Intention et pourquoi

Le downcall `wl_proxy_receive` (`Wayland_h.kt`) vise un symbole qui n'existe pas dans
`libwayland-client` : `WaylandDataOffer.receive(mime)` retourne donc toujours `-1`
silencieusement, et la lecture du presse-papiers / drag-and-drop est morte. Par ailleurs,
un échec de dispatch est indiagnostiquable faute de `wl_display_get_error` /
`wl_display_get_protocol_error`, et il n'existe aucun accès à l'identité d'un proxy
(`wl_proxy_get_id` / `wl_proxy_get_class`). PR follow strictement additive : aucun
changement du modèle de dispatch, aucune nouvelle façade de protocole.

## Approches considérées

- **A — Fix clipboard seul** : remplace le downcall fantôme par le vrai chemin pipe.
  Rejeté comme périmètre unique : les diagnostics sont trivials à ajouter et leur absence
  coûte cher en debug.
- **B — Fix + diagnostic core (retenue)** : A plus `get_error`, `get_protocol_error`,
  `get_id`, `get_class`. Tout est additif, tests JVM existants suffisent.
- **C — Core complet avec queues** : change l'architecture de dispatch (la façade est
  mono-queue, la boucle d'événements vit dans `kadre-wayland`). Follow séparé.

## Contenu

### 1. Fix `WaylandDataOffer.receive(mime): Int`

Vrai chemin Wayland, signature inchangée :

1. `pipe2` (downcall POSIX déjà présent dans `Wayland_h.kt`) → `(readFd, writeFd)`.
2. Marshal de `wl_data_offer.receive(mime, writeFd)` via le handle existant
   `wlDataOfferReceive` (`Wayland_h.kt:959` — descripteur
   `void(proxy, opcode, iface, version, flags, string, int)`, déjà la bonne forme,
   simplement inutilisé à cause du downcall fantôme) ; opcode
   `WL_DATA_OFFER_RECEIVE` (= 1, déjà généré).
3. Fermer `writeFd` côté client après l'envoi (le compositeur reçoit son propre doublon) ;
   retourner `readFd`, que l'appelant lit puis ferme (`close` POSIX déjà lié).
4. Supprimer `wlProxyReceiveFd` et son commentaire mensonger ; -1 uniquement si un
   handle manque (et alors au moins une fois avec un warning, à la `CachedGlobalManager`).

### 2. Diagnostic display

- Downcalls `wl_display_get_error` → `int(display)` et
  `wl_display_get_protocol_error` → `uint(display, ADDRESS*3 sortants : interface, id
  requête, message)`.
- Façade : `WaylandClient.checkError(): WaylandDisplayError?` — `null` si sain ;
  sinon une petite classe scellée `Local(code)` / `Protocol(code, interfaceName,
  requestId, message)` ; interface et message décodés en Kotlin, jamais fuités.
- `expectOk` / `dispatchPending` continuent leur comportement actuel ; le diagnostic
  reste un appel explicite du consommateur.

### 3. Introspection proxy

- Downcalls `wl_proxy_get_id` → `uint(proxy)` et `wl_proxy_get_class` → `const char*`.
- Helpers top-level `proxyObjectId(proxy): UInt` et `proxyClassName(proxy): String?`
  (proches de `WaylandProxyLifecycle`), facades non touchées dans cette PR.

## Tests

- **Rouge d'abord** (relever avant de corriger) : un test qui exige que `receive`
  retourne un fd lisible échoue aujourd'hui (`-1`), passe après fix.
- Wire-probe déterministe : la requête marshale bien `(string, fd)` sur l'opcode 1 et
  `writeFd` est fermé côté client.
- Intégration auto-sélection (source offrant un mime → lecture via `receive`) si le
  runner wlroots l'expose ; sinon le wire-probe fait foi.
- `checkError()` sur display sain → `null` ; `proxyObjectId` stable et non nul ;
  `proxyClassName` retourne `"wl_display"` / `"wl_registry"`.

## Non-goals

Multi-queues (`create_queue`, `set_queue`, `roundtrip_queue`…), façades de protocoles
(pointer-constraints, activation, presentation-time, dmabuf…), animation de curseur
(`wl_cursor_frame*`), `wayland-egl`. Chacun est un follow candidat, pas celui-ci.

## Laisser au build

Placement exact des handles dans `Wayland_h.kt`, découpage des fichiers de test
(`WaylandIntegrationTest.kt` vs nouveau wire probe), formulation du warning une fois
si les handles manquent.
