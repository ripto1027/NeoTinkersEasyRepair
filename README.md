# Neo Tinkers' Easy Repair

Easily repair your Neo Tinkers' tools!

Neo Tinkers' Easy Repair is a NeoForge 1.21.1 addon for [Neo Tinkers'](https://www.curseforge.com/minecraft/mc-mods/neotinkers), based on [Tinkers' Easy Repair](https://github.com/ripto1027/TConstructEasyRepair).

This mod adds Repair Item Pouches that automatically repair your tools when they are about to break, using the repair materials stored inside them.

## Repair Item Pouches

There are three tiers of pouches, each with a different storage capacity.

| Pouch | Inventory slots |
| --- | ---: |
| Repair Item Pouch I | 9 |
| Repair Item Pouch II | 18 |
| Repair Item Pouch III | 27 |

Pouches can store repair materials registered by Neo Tinkers' as well as repair kits.

### How to Use

1. Hold a Repair Item Pouch in your main hand and right-click to open its inventory.
2. Put the appropriate repair materials or repair kits inside the pouch.
3. Keep the pouch in your inventory.
4. When a Neo Tinkers' tool is about to break, it will automatically be repaired using the available compatible materials from your pouches.

You can also press **Shift + R** (default keybind) to open a pouch without having to hold it in your hand.

### Automatic Repair

- The amount of durability restored is calculated using Neo Tinkers' material repair recipes and the tool's repair modifiers.
- Repair materials are consumed as needed. If there are not enough compatible materials to fully repair a tool, the available materials are used for a partial repair.
- If no compatible repair material is available in your pouches, the tool breaks normally.
- You receive a notification when the repair materials run out or a repair attempt fails.

### Crafting and Upgrading

- **Repair Item Pouch I:** Craft with four pieces of leather in the corners and four iron ingots along the edges, leaving the center empty.
- **Repair Item Pouch II:** Place a Repair Item Pouch I in the center of the crafting grid and four gold ingots in the adjacent slots.
- **Repair Item Pouch III:** Place a Repair Item Pouch II in the center of the crafting grid and four diamonds in the adjacent slots.

Upgrading a pouch preserves its stored items.

## Curios Integration

[Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) is optional.

When Curios is installed, you can equip a Repair Item Pouch in the dedicated Pouch slot instead of carrying it in your regular inventory. Equipped pouches are checked before pouches in your inventory, both for automatic repair and for the Shift + R shortcut.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.268 or later in the 21.1 series
- [Neo Tinkers'](https://www.curseforge.com/minecraft/mc-mods/neotinkers) 3.12.1-v40 or later
- [Neo Mantle](https://www.curseforge.com/minecraft/mc-mods/neomantle) 1.21.0-v30 or later
- [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) 9.5.1 or later (optional)

This is a separate NeoForge port. Pouches and their saved contents from the original Forge version are not automatically migrated.

## License

MIT License.
