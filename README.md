# StatureFy 1.2.2

**Visual player statures for Minecraft Java Edition — Fabric, Forge and NeoForge.**

StatureFy changes the rendered proportions of players, not their gameplay hitbox, collision box or interaction reach. Choose **Chibi, Teen, Vanilla, Tall, Enderman or Chunky** for your player, globally, or for selected players. Adjust first-person hand scale, optionally change visual camera height, and share statures with compatible clients. The menu includes a live preview and a player list.

[Download StatureFy 1.2.2](https://github.com/SiSoyKuri/StatureFy/releases/tag/1.2.2) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/staturefy) · [Modrinth](https://modrinth.com/mod/staturefy)

> **Multiplayer:** you can use the visual client mod on vanilla servers, subject to their rules. Other players see your chosen appearance only when they use a compatible StatureFy client and stature sharing is available/enabled (e.g. a compatible server-side mod or StatureFy-Relay). A vanilla client does not gain the custom model. This is not a guarantee of acceptance by every PvP server or anticheat. Camera height is visual; gameplay targeting remains vanilla rather than increasing reach.

## Downloads and installation

Download **one** JAR for your exact game version and loader. Put it in `mods`, replacing any older StatureFy JAR. Do not mix builds. **Minecraft 26.4.1:** on Fabric, use the existing `staturefy-1.2.2+26.4-fabric.jar`; on NeoForge, use the new `staturefy-1.2.2+26.4.1-neoforge.jar`.

| Minecraft | Java | Fabric Loader tested | Fabric API tested | Forge tested | NeoForge tested |
|---|---:|---|---|---|---|
| 1.20.1 | 17 | 0.20.1 | 0.92.13 | 47.4.29 | 47.1.106 |
| 1.21.1 | 21 | 0.20.1 | 0.116.19 | — | 21.1.268 |
| 1.21.11 | 21 | 0.20.1 | 0.141.7 | — | 21.11.48 |
| 26.1.2 | 25 | 0.20.1 | 0.155.5 | — | 26.1.2.130 |
| 26.2 | 25 | 0.20.1 | 0.160.0 | — | 26.2.0.95 |
| 26.3 | 25 | 0.20.1 | 0.170.0 | — | 26.3.0.119 |
| 26.4 | 25 | 0.20.1 | 0.170.1 (26.4.1 API build used in QA) | — | 26.4.0.34-beta |
| 26.4.1 | 25 | 0.20.1 | 0.170.1+26.4.1 | — | 26.4.1.7-beta |

Fabric requires Fabric API; Mod Menu is optional. Forge and NeoForge use their own matching loader, not Fabric API. Cloth Config is not a required dependency for these JARs. The minimum versions declared in the metadata are not a claim that every older or newer loader combination was tested. Only the exact Minecraft versions above are covered by this test matrix.

## Compatibility: what was actually tested

QA completed on December 27, 2026 using real Minecraft clients, fresh worlds, an RTX 5070 and the release candidate's exact rendering code. **Initial 1.2.2 QA: 15 Minecraft/loader builds completed in-world tests, 172 successful executions including repetitions and controls, 784 profile checks, 7,847 screenshots.**

**26.4.1 follow-up (27 December):** the existing Fabric 26.4 JAR completed all six statures with armor, capes, camera, swimming, sprinting and crouching on 26.4.1, and also completed a separate Punchy Faces + Sodium run. NeoForge 26.4 explicitly rejected 26.4.1; a dedicated 26.4.1 JAR was made by adjusting only its loader descriptor and validated in a fresh world with all six statures, armor, capes, camera, swimming, sprinting and crouching. The final clean JAR was independently re-tested without modifying its contents. This brings support to **16 JARs covering 17 exact Minecraft/loader pairings**. Other optional mods were not re-tested exhaustively in 26.4.1. The final 1.2.2 artifacts differ from the tested candidates only in their loader version descriptor (removing the development version suffix); every other archived entry was verified byte-for-byte, and SHA-256 checksums are supplied.

Legend: **✓** = in-game runs completed with the listed supported version installed. **L** = limited test (loaded and player/armor behavior verified, not individual account cosmetics). **—** = not tested in this pairing; do not infer incompatibility, and do not assume support. The tests used independent mod groups, not all mods installed simultaneously.

| Minecraft / loader | Punchy + Moves Faces | SPA + FA Player + JE | HMI | Better Capes | Essential / Cosmetica | Touch'n Motion |
|---|---|---|---|---|---|---|
| 1.20.1 Fabric | ✓ | ✓ | — | ✓ | L / L | — |
| 1.20.1 Forge | ✓ | ✓ | — | — | L / L | ✓ |
| 1.20.1 NeoForge | — | ✓* | — | — | — / — | — |
| 1.21.1 Fabric | ✓ | ✓ | ✓ | ✓ | L / L | ✓ |
| 1.21.1 NeoForge | ✓ | ✓ | ✓ | — | L / L | ✓ |
| 1.21.11 Fabric | ✓ | ✓ | ✓ | ✓ | L / L | ✓ |
| 1.21.11 NeoForge | ✓ | ✓ | ✓ | — | L / L | — |
| 26.1.2 Fabric | — | ✓ | ✓ | ✓ | L / L | ✓ |
| 26.1.2 NeoForge | — | ✓ | ✓ | — | L / L | — |
| 26.2 Fabric | ✓ | ✓ | ✓ | ✓ | L / L | ✓ |
| 26.2 NeoForge | ✓ | ✓ | ✓ | — | L / L | — |
| 26.3 Fabric | ✓ | ✓† | ✓ | ✓ | L / L | ✓ |
| 26.3 NeoForge | ✓ | ✓ | ✓ | — | L / L | — |
| 26.4 Fabric | ✓ | — | ✓ | ✓ (without SPA) | L / — | — |
| 26.4 NeoForge | — | — | — | — | — / — | — |
| 26.4.1 Fabric | ✓ | — | — | — | — / — | — |
| 26.4.1 NeoForge | — | — | — | — | — / — | — |

\* NeoForge 1.20.1 used the compatible Forge SPA 2.1.0, EMF 3.2.2 and ETF 7.1 builds in the test. This is not a separate official NeoForge SPA release.  
† See the Java troubleshooting note below.

### Tested third-party versions

| Project | Version used | Scope |
|---|---|---|
| [Punchy](https://modrinth.com/mod/punchy-fpa) | 3.2c; 3.2d (Fabric 26.4/26.4.1) | First-person hand scale on/off and perspective changes; see matrix. |
| [Punchy Moves](https://modrinth.com/mod/punchymoves) / Faces | 1.1 + bundled Expressions 1.0.9; 1.1d + Expressions 1.1.0 (Fabric 26.4/26.4.1) | Actual face/head transformations and real skin rendering, with Just Expressions disabled for the isolated Faces probes. |
| [SmoothPlayerAnimations](https://modrinth.com/mod/smoothplayeranimations) | 2.1.0 | CEM Engine on/off, cape physics on/off, six statures, armor, head, swimming and cape placement in tested configurations. |
| [FA: Player Extension](https://modrinth.com/resourcepack/fa-player-extension) | 1.1 | Resource pack loaded in SPA tests with the compatible EMF/ETF pair. |
| [Just Expressions](https://modrinth.com/resourcepack/just-expressions) | 1.2.1 | Tested separately from Punchy Faces; facial alignment, including with SPA CEM on/off on Fabric 26.3. |
| Entity Model Features (EMF) / Entity Texture Features (ETF) | 3.3.17 / 7.2.11; legacy NeoForge 1.20.1: 3.2.2 / 7.1 | Model/texture rendering and preview behavior. Fabric 26.4 full-pack case also used 3.3.17 / 7.2.11. |
| Hold My Items (HMI) | 6.0.1 | Hands on/off in eleven compatible Minecraft/loader combinations. |
| Better Capes | 1.6.2 | Thirteen runs: Fabric 1.20.1 through 26.3 with SPA CEM and physics on/off; Fabric 26.4 without SPA. |
| Essential Mod | 1.5.3 | Loaded and player/armor behavior tested; not all account-specific cosmetics or adjustment sliders were re-tested. |
| [Cosmetica](https://modrinth.com/mod/cosmetica) | 2.0.2 | Loaded in supported configurations; authenticated accessory rendering was not fully tested. |
| [Touch'n Motion](https://www.curseforge.com/minecraft/mc-mods/touch-and-motion) | 1.0.5 + EMF Compat Core 2.4.0 | Seven game/loader combinations completed; the specific fence-lean pose was not confirmed. |
| Sodium | 0.8.15 (Fabric/NeoForge 1.21.11); 0.9.4 (Fabric 26.4/26.4.1) | In-game checks in those configurations, including actual Vulkan 26.4. Prior optimized-renderer fix retained. |
| Embeddium / Rubidium | Legacy rendering-path checks | Mapped compatibility fixtures were checked, not all configurations in-game; no blanket claim. |

**Older, newer and unofficial versions of these mods were not exhaustively tested.** In particular, no official compatible Punchy Moves build was available in the tested setup for NeoForge 1.20.1, Fabric/NeoForge 26.1.2 or NeoForge 26.4. SPA had no official 26.4 counterpart in the matrix. The optional Actions & Beyond and Class Selector integrations are not part of this update.

## What's fixed in 1.2.2

- Fixed armor alignment: missing helmets on Chibi/Teen, stretched or floating Enderman helmets, and chestplates clipping into Chunky's torso in affected builds.
- Corrected player preview and the Chibi tooltip appearing before a selection. Fixed 1.20.1 preview model creation exhausting EMF's repeated-model limit.
- Improved SmoothPlayerAnimations with CEM on/off, including Chunky torso depth, armors, and facial expressions.
- Fixed Enderman head distortion at extreme viewing angles, swimming proportions and name-tag height.
- Fixed cape positioning, sudden cape movement, physics on/off and armor clearance for Chunky; corrected incorrectly mapped cape calls that could crash Fabric 1.21.11.
- Fixed Punchy Moves Faces alignment for Chibi, Teen and Enderman, including the actual Fabric 26.4 rendering path. Verified the real facial layer without substituting Just Expressions.
- Fixed a reproducible `Pose stack not empty` crash when Punchy Moves cancels player rendering during perspective changes in 1.21.1 Fabric/NeoForge.
- Fixed startup conflict with optimized model-part rendering (Sodium), improved optional compatibility hooks, and retained the legacy renderer adaptation.
- Restored Essential cosmetic discovery and adjustment controls in affected builds, and refined selected default cosmetic scales without replacing saved custom adjustments.
- Improved Touch'n Motion compatibility with compatible resource packs, retaining the original visual-only gameplay behavior.

### Scenarios verified

- Launch, create and enter a new world, inspect all six statures and menu previews.
- Four-piece armor, equipped items, first/third person, hand-scale on/off, camera-height on/off, extreme pitch, sprinting, crouching and swimming.
- Vanilla/SPA cape with and without chestplate; CEM and cape physics toggles; Better Capes in listed pairings.
- Punchy and Punchy Moves Faces actual layer alignment rather than generated eyes. In ten isolated compatible builds, Chibi/Teen/Enderman had 900/900 matching comparisons, plus actual Fabric 26.4 Vulkan proof. Four modified legacy pairings were retested twice, yielding 1,440/1,440 matching head/face comparisons across all six profiles.
- SPA + FA Player and Just Expressions combinations were loaded and inspected separately; no claim that every facial animation of every resource pack was triggered.
- Local client-to-client sharing in Fabric 26.4: six shared statures, individual Teen override, viewing shared statures disabled (Vanilla), re-enabled (Chunky), and remote name tags. No public server or server anticheat test.
- Standing hitbox unchanged versus Vanilla in all tested profiles; the mod does not change interaction reach or gameplay aim.

### Known limits / troubleshooting

- On 26.4.1, Fabric was tested with Fabric API 0.170.1+26.4.1, Punchy 3.2d, Punchy Moves 1.1d and Sodium 0.9.4; NeoForge 26.4.1.7-beta was tested without optional mods. The Better Capes 1.6.2+26.4 JAR declares Minecraft 26.4 exactly; no 26.4.1 Better Capes run was performed. No blanket compatibility claim is made for other 26.4.1 mod combinations.

- Fabric 26.3 intermittently experienced native Java crashes (jvm.dll, 0xc0000005 / 0xc0000409), including a matching run without StatureFy. Microsoft OpenJDK 25.0.5.1+2 completed all four targeted retries. This is not a proven universal fix or definitive attribution to Java alone. If a native crash persists, provide the crash report and exact Java/mod versions.
- If Just Expressions shows black eyes, check Entity Texture Features' skin-transparency settings. Do not assume a missing expression is generated by StatureFy.
- The specific Touch'n Motion fence-lean pose and all account-specific Essential/Cosmetica accessories remain unverified. Older third-party mod versions are not guaranteed compatible.
- No finite test can guarantee no crashes on every modpack, server, device or graphics driver. If a problem appears, please [open an issue](https://github.com/SiSoyKuri/StatureFy/issues) with game/loader/StatureFy version, optional mod and resource-pack versions, configuration, steps, and the relevant `latest.log` or crash report (remove private data).

## Español

**StatureFy 1.2.2** cambia las proporciones visuales del jugador sin modificar hitbox, colisiones ni alcance. Incluye seis estaturas, ajuste visual de cámara/manos, menú con vista previa y controles de estatura global, individual y compartida. Descarga un único JAR de la versión y loader exactos de la tabla.

Las tablas anteriores documentan las versiones de Minecraft, loaders y mods realmente probadas. **✓** significa que la combinación completó partidas; **L** indica prueba limitada (carga, modelo y armadura, no todos los cosméticos de una cuenta); **—** significa que no fue probada. No significa automáticamente que sea incompatible. No todas las versiones antiguas de los mods ni todas las combinaciones posibles se han comprobado.

Se corrigieron cascos, pecheras y capas mal posicionados, tamaño y animaciones de Enderman, nametags, vistas previas, expresiones reales de Punchy Moves y Just Expressions, profundidad de Chunky con SPA sin CEM, compatibilidad de cosméticos y crasheos de renderizado. Las pruebas incluyen seis estaturas, armadura, mano y cámara en primera persona, tercera persona, nado, carrera, agacharse, capas con físicas, CEM on/off y sincronización local. Los 15 JARs de la publicación inicial fueron verificados; las clases y demás recursos de la compilación probada no cambiaron al normalizar la versión final 1.2.2. Se añadió compatibilidad con Minecraft 26.4.1: el JAR Fabric 26.4 existente funciona sin cambios y NeoForge tiene un JAR específico comprobado en partida con las seis estaturas. Además se comprobaron Punchy Moves Faces y Sodium en Fabric 26.4.1. No se repitieron todas las compatibilidades opcionales en esa versión. En total, 16 JARs cubren 17 combinaciones de Minecraft y loader.

**Advertencias:** en Fabric 26.3 se reprodujo un cierre nativo de Java incluso sin StatureFy; cuatro reintentos con Microsoft OpenJDK 25.0.5.1+2 funcionaron. Quedan sin verificar todos los cosméticos vinculados a cuentas y la pose concreta de apoyarse en la valla de Touch'n Motion. El mod no garantiza aprobación en todos los servidores PvP.

## Source and credits

The existing main-branch Gradle project is an earlier Fabric source snapshot (26.3, 1.1.1); the 1.2.2 download assets are the verified multi-loader binaries. The release includes the final source-delta files for the last compatibility fixes, not a complete reproducible source tree for all 16 builds. Choose the JAR assets, not GitHub's automatic source archives, to install the mod.

StatureFy source is licensed under the [MIT License](LICENSE). Included third-party resources retain their own licenses. **MineCrafter** by MadPixel Designs (PurePixel) is credited in the bundled unchanged original archive under its noncommercial terms; this GitHub distribution is free and noncommercial. Silkscreen includes its own license notice.
