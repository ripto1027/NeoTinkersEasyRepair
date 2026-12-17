# Neo Tinkers' Easy Repair

Work-in-progress native NeoForge 1.21.1 port of [Tinkers' Easy Repair](https://github.com/ripto1027/TConstructEasyRepair).

## Development targets

- Minecraft 1.21.1, Java 21, NeoForge 21.1.268
- Neo Tinkers' 3.12.1-v40, Neo Mantle 1.21.0-v29
- Optional Curios API 9.5.1
- Mod ID `neoeasyrepair`; group ID and Java package `stan.ripto.neoeasyrepair`.
- The previous `easyrepair` namespace is not migrated automatically.

## Build

The published Neo Mantle v29 jar is a loader wrapper. Gradle extracts its embedded mod jar into `build/dependencies/neomantle` for the development classpath. The extraction runs before compilation and on IDE sync; no manual jar extraction is required. Use the normal Neo Mantle distribution in a production mods folder.

Run `./gradlew build` (Windows: `gradlew.bat build`). Use `runClient`, `runServer`, or `runData` for development. Compilation and in-game tests are pending.

## Migration status

- [x] Import sources, models, textures and translations
- [x] Configure ModDevGradle and NeoForge mod metadata
- [x] Port pouch storage, capabilities, menus and networking
- [x] Port recipe codec and automatic repair hook
- [x] Migrate data generator APIs
- [ ] Verify dependency resolution and compilation
- [ ] Test all pouch tiers, upgrades, persistence, dedicated server, Shift+R, tool/armor/Curios repair and insufficient material behavior
- [ ] Verify compatibility with old Forge saves (legacy pouch capability conversion is not implemented)
