# Creaking Rose Gold

A sister mod to [Rose Gold Equipment](https://github.com/jeejeekay/rose-gold-equipment) (**required**), like
[Wither Rose Gold](https://github.com/jeejeekay/wither-rose-gold). Upgrades rose gold tools and armor in the smithing table.

**Initial version:** textures are placeholders (RGE's recoloured), and the recipes marked placeholder are waiting for final ones.

| Item | How you get it |
|---|---|
| Creaking Rose Smithing Template | woodland mansion chests (25%). Copy it: template top-middle, pale oak log below it, 7 resin clump around (makes 2) *(placeholder)* |
| Creaking Rose Gold Ingot | 1 pale oak log, 4 resin clump, 4 rose gold ingot, any shape (makes 4) *(placeholder)* |
| Sword, spear, pickaxe, shovel, axe, hoe, helmet, chestplate, leggings, boots | Smithing table: template + rose gold item + ingot |

Stats: diamond mining level, durability, damage, armor and toughness; rose gold's mining speed (10) and enchantability (45).
Repairs with resin clumps in an anvil. The spear uses the rose golden spear's timings for now.

**Set bonus: Creaking Rosey** (built in, works alongside enchantments):
- **Deflect:** a hit from a mob or player (melee or projectile) has a 25% chance to do no damage at all, with the sound a creaking makes when its heart protects it. 50% while sneaking.

## Settings

In game: **Mods -> Creaking Rose Gold -> Config** (NeoForge built in; Fabric needs Mod Menu + Cloth Config). Changes apply straight away.

| Setting | Default | |
|---|---|---|
| Deflect Chance | 0.25 | Chance (0-1) that a hit from a mob or player does no damage at all. |
| Sneaking Multiplier | 2.0 | The deflect chance is multiplied by this while sneaking (2 = 25% becomes 50%). |
| Show Creaking Rosey Effect | on | Show the 'Creaking Rosey' effect while the full set is worn. The bonus works either way. |

## Layout

Same as RGE and WRG: one branch per Minecraft version (`mc/1.21.11`, `mc/26.1`, `mc/26.2`, `mc/26.3`), each with a
`neoforge/` and a `fabric/` folder. To run it from the source, put the matching RGE jar in `<loader>/libs/` (CI builds RGE first).

The code is generated, together with the other sister mod, by `tools/generator/make_sister.py <mod id> <branch>` from the
same-named branches of Wither Rose Gold (build setup) and RGE (textures). Change the generator, not the generated files, while
the mods are still being built together.

