![Drakebond](docs/images/banner.png)

# Drakebond

**Teach the dragon you already ride to fight beside you.** Earn experience by flying together and defeating monsters, spend points on six skills, then equip two abilities your dragon can use in battle.

[Quick start](#quick-start) · [Player guide](docs/guide.md) · [Руководство на русском](docs/ru.md) · [Configuration](docs/configuration.md) · [Changelog](CHANGELOG.md)

| Target | Version |
| --- | --- |
| Minecraft Java Edition | 1.20.1 |
| Forge | 47.4.20 tested |
| [Dragon Mounts: Legacy](https://www.curseforge.com/minecraft/mc-mods/dragon-mounts-legacy/files/5335579) | 1.2.3-beta required |
| Java | 17 |
| Drakebond | 1.3.0 · beta |

The interface follows your Minecraft language. **English and Russian** are included. Better MC is optional.

## Quick start

1. Back up your world. Put the required Dragon Mounts: Legacy file and a single Drakebond JAR into the Forge profile’s `mods` directory. When upgrading, replace the previous Drakebond JAR.
2. Stand within 10 blocks of your tamed dragon or mount it. Press **G**. Aim at a particular dragon to select it when several are nearby.
3. Bring **4 bones and 2 leather**. Choose **Abilities → Stunning Roar → Learn I → Spend materials** to teach Stunning Roar. The menu closes for the ritual.
4. Open **G** again, select the learned ability and click **LMB** or **RMB** to equip it. At rank II, mount your dragon and use the matching button even with items in both hands. An equipped rank II or III ability takes priority over normal item use. Clear a slot to restore its normal action.

> **Terrain damage is enabled by default.** Explosive Orb can destroy blocks during autonomous combat as well as manual use. Set `autoBreakBlocks` or `breakBlocks` to `false` in `config/drakebond/abilities.json` before training near builds.

![The ability screen with two assigned abilities](docs/images/01-abilities.png)

## Carry your supplies

Learn **Pack Carrier** in the Abilities tab. The winged chest on the right opens your dragon’s storage. Unlock 27, 54 or 108 slots while keeping both combat abilities equipped. Items travel with your dragon and drop if it dies.

[Recipes and controls](docs/guide.md#pack-carrier) · [Рецепты и управление](docs/ru.md#переноска)

![Pack Carrier at rank III](docs/images/pack-carrier.png)

## Bring your dragon across dimensions

Right-click your dragon with the **Dragon Gate Staff** before leaving. In another dimension, right-click the air and hold the staff as the portal opens 20 blocks away. Your dragon crosses over and flies to you. A dragon already in your dimension stays where it is.

[Recipe and summoning rules](docs/guide.md#dragon-gate-staff) · Flight progression now awards **3 XP per 200 horizontal blocks**.

![Aster emerges through the Dragon Gate](docs/images/dragon-gate.png)

## Train each dragon differently

- **50 levels.** A dragon earns XP from victories, nearby assists and horizontal flight with its owner.
- **Six skills.** Divide 50 points among 60 possible ranks. Preview Hunter, Guardian or Traveler, then adjust the build before applying it.
- **Three talent choices.** Pick one of two perks at levels 10, 25 and 40. Change your choices outside combat without losing XP.
- **Six combat abilities.** Learn rank I for autonomous use, rank II to cast from the saddle and rank III for stronger effects. Each dragon keeps its own progress and equipment.

| Learning ritual | Mounted targeting |
| --- | --- |
| ![A dragon surrounded by golden particles](docs/images/02-ritual.png) | ![Arcane Orb target and the two mounted slots](docs/images/03-target.png) |

Screenshots were captured in a staged Forge test world with Dragon Mounts: Legacy. The dragon model comes from that mod. Test levels and materials were assigned for the demonstration. The illustrated banner and project avatar are AI-generated branding.

## Development

Use a JDK 17 installation and the checked-in Gradle wrapper. On Windows run `gradlew.bat clean build`. On Linux or macOS run `./gradlew clean build`. See [BUILD.md](BUILD.md) for the release workflow and checks.

This release was tested in single-player with an integrated Forge server. A dedicated server and third-party dragon forks have not been verified. See [known limitations](docs/guide.md#known-limitations).

## Credits and license

Drakebond by **Clauzer**. Unofficial add-on for Dragon Mounts: Legacy by Kay9Unit and contributors. Development assisted by OpenAI Codex. [GPL-3.0-only](LICENSE) · [Third-party notices](NOTICE.md).

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.
