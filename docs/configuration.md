# Ability configuration

The server reads `config/drakebond/abilities.json` at startup. The file is created if missing. Exit the world or stop the server before editing it. [Default recipes](../src/main/resources/abilities.json)

| Field | Default | Effect |
| --- | --- | --- |
| `breakBlocks` | `true` | Allow Explosive Orb to break terrain, subject to mob griefing and Forge hooks. |
| `autoBreakBlocks` | `true` | Allow terrain damage when a dragon casts automatically. Requires `breakBlocks`. |
| `autoCast` | `true` | Let unmounted dragons use their equipped abilities in combat. |
| `friendlyFire` | `false` | Allow effects against allied entities and other pets. The owner and riders stay protected. |
| `hurtOtherPlayers` | `false` | Allow damage to other players when server PvP and team rules allow it. |

For a building server, set both block switches to `false` before entering the world. The orb still deals area damage.

Each of `blast`, `arcane`, `roar`, `flame`, `frost` and `grace` has three level gates in nondecreasing order from 1 to 50. Cooldowns accept 1 to 600 seconds. Each of the three recipe objects takes one to three entries of 1 to 64 items. Standard item IDs and item tags are supported.

Pack Carrier uses `skills.cargo.levels` and `skills.cargo.recipes` with the same rules. This passive ability has no cooldown. Its three storage sizes are fixed. A file from an earlier release inherits the bundled Pack Carrier entry if it is missing. To change it, copy just the `cargo` entry from the defaults into `skills`.

For example, replace the **second** recipe object under `skills.roar.recipes` with this object to allow compatible modded iron ingots.

~~~json
{"minecraft:bone_block": 2, "#forge:ingots/iron": 4}
~~~

Invalid configuration disables purchases, automatic casting and block damage until corrected. An empty or unknown item tag cannot be paid. Check the log, restore the defaults if needed and restart the server.
