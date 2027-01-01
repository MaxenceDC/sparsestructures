# Changelog

Each version below needs a title like `## 1.2.3 - YYYY-MM-DD`: its section is what gets published on Modrinth and CurseForge.

## 3.2 - 2027-01-01

- Fixed a possible freeze or crash while loading a world on Minecraft 26.1 and above, thanks to [rianfalltwilight-lab](https://github.com/rianfalltwilight-lab) and [therealarthur](https://github.com/therealarthur) ([#69](https://github.com/MaxenceDC/sparsestructures/issues/69), [#73](https://github.com/MaxenceDC/sparsestructures/pull/73))
- The file name in the feedback of `/dumpstructuresets` can now be clicked to open the file, in singleplayer or when hosting a LAN world ([#52](https://github.com/MaxenceDC/sparsestructures/issues/52))
- Added translations for Spanish (Spain and Mexico), German, Chinese (Simplified and Traditional), Japanese, Portuguese (Brazil and Portugal), Russian, Polish, Korean, Ukrainian, Turkish and Italian (AI-generated)
- Fixed the feedback of `/dumpstructuresets` always being partly in English on servers, and the file name not being underlined

## 3.1.6 - 2026-12-21

- Updated to Minecraft 26.4.1

## 3.1.5 - 2026-10-03

- Updated to Minecraft 26.3

## 3.1.4 - 2026-07-11

- Updated to Minecraft 26.2
- Removed unnecessary logging on NeoForge

## 3.1.3 - 2026-07-07

*Fabric only*

- Fixed the mod having no effect on Fabric 26.1.x ([#65](https://github.com/MaxenceDC/sparsestructures/issues/65))

## 3.1.2 - 2026-05-10

- Updated to Minecraft 26.1.2 ([#64](https://github.com/MaxenceDC/sparsestructures/issues/64))
- Dropped support for Forge

## 3.1.1 - 2025-12-25

- Updated to Minecraft 1.21.11

## 3.1 - 2025-10-30

- Updated to Minecraft 1.21.10
- Added localization (currently only `en_us` and `fr_fr`)

## 3.0 - 2025-04-16

- Updated to Minecraft 1.21.5
- Added a Forge version
- Added the option to disable structures, with a factor of `0`
- Added the `idBasedSalt` option, which bases the salt of structures on their ID (see the README)
- Cleaned up the code

Later released for other Minecraft versions:

- 1.20.1, on Fabric and Forge (2025-04-22)
- 1.21.1 (2025-04-23)
- 1.21.8 (2025-08-14)

## 2.2.1 - 2025-01-06

- Updated to Minecraft 1.21.3 and 1.21.4
- The feedback of `/dumpstructuresets` now depends on whether the mod runs on a server ([#37](https://github.com/MaxenceDC/sparsestructures/issues/37))

## 2.2 - 2024-06-24

- Updated to Minecraft 1.21
- Added a NeoForge version
- Added the `/dumpstructuresets` command
- Fixed [MC-177381](https://bugs.mojang.com/browse/MC-177381)
- Raised the limit of 4096 chunks for the spacing and separation of structures to the maximum integer

Later released for other Minecraft versions:

- 1.20.1, on Fabric (2024-07-10)
- 1.20.4, 1.20.5 and 1.20.6 (2024-07-10)
- 1.21.1 (2024-09-16, [#34](https://github.com/MaxenceDC/sparsestructures/pull/34))

## 2.1.3 - 2024-05-16

- Updated to Minecraft 1.20.5 and 1.20.6, thanks to [SequentialEntropy](https://github.com/SequentialEntropy) ([#27](https://github.com/MaxenceDC/sparsestructures/pull/27))

## 2.1.2 - 2024-01-05

- Fixed the config file getting mixed up with the one of High-speed Rail ([#18](https://github.com/MaxenceDC/sparsestructures/issues/18))

## 2.1.1 - 2024-01-04

- Fixed a crash with structures that don't define a spacing or separation, such as with Mine Cells ([#12](https://github.com/MaxenceDC/sparsestructures/issues/12))

## 2.1 - 2023-11-09

- Now compatible with both Minecraft 1.19 and 1.20, up to 1.20.4
- Fixed a crash when the spacing or separation of a structure exceeded 4096 ([#8](https://github.com/MaxenceDC/sparsestructures/issues/8)), which also happened with ChoiceTheorem's Overhauled Village ([#5](https://github.com/MaxenceDC/sparsestructures/issues/5))
- Fixed the mod not working with Repurposed Structures ([#3](https://github.com/MaxenceDC/sparsestructures/issues/3))

## 2.0 - 2023-10-23

- The mod is now configurable (see the README)
- Updated to Minecraft 1.20.2

## 1.1 - 2023-09-09

- Made the JAR file much smaller (from 2.8 MB to 98 KB) by removing unnecessary images

## 1.0 - 2023-09-07

- First release, on Fabric for Minecraft 1.19 to 1.20.1
