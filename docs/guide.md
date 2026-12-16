# Player guide • Drakebond 1.3.0

## Find your dragon

Press **G** while mounted or near a tamed dragon that belongs to you. Your current mount has priority. Otherwise aim at a dragon, or the game will choose the nearest one you own within ten blocks. You can rebind the key under Drakebond in Controls. The game keeps running while you plan.

| Russian label | English controls |
| --- | --- |
| Навыки | Skills. Select a skill and use − or + to adjust its rank. |
| Таланты | Talents. Select one perk from each unlocked pair. |
| Журнал | Journal. Check applied stats, kills, assists and distance flown. |
| Стили | Presets. Preview Hunter, Guardian or Traveler. |
| Способности | Abilities. Spend materials and equip up to two abilities. |
| Примерить / Применить | Preview a build / apply your changes. |
| Отменить / Сбросить | Undo unsaved changes / clear the draft. Apply to confirm a reset. |
| Изучить / Потратить | Learn / confirm spending the listed materials. |
| ЛКМ / ПКМ | Primary attack / secondary use. Left and right mouse by default. |

## Pack Carrier

Press **G → Abilities → Pack Carrier** and learn rank I. Reopen the menu and click the winged chest on the right, or use **Open storage** on the ability page. Each dragon carries its own items. Pack Carrier is passive, so both combat slots stay available.

| Rank | Dragon level | Storage | Materials |
| --- | --- | --- | --- |
| I | 1 | 3 × 9 · 27 slots | 1 chest, 4 leather |
| II | 10 | 6 × 9 · 54 slots | 1 chest, 4 iron ingots, 4 leather |
| III | 25 | 9 × 12 · 108 slots | 2 chests, 4 gold ingots, 1 diamond |

Only the owner can open storage, either nearby or mounted. Shift-click moves stacks between inventories. Select the arrow or press **G** to return to the skill menu. Finish editing any unsaved skills before opening storage.

The same slots persist through upgrades, world reloads and Dragon Gate travel. The last upgrade changes the grid width, so some stacks appear on a different row. If the dragon dies, it drops its cargo. Empty each dragon’s storage before removing or downgrading the mod.

## Dragon Gate Staff

Craft a reusable staff with two gold ingots, one ender pearl, one amethyst shard and a stick. You can find every ingredient in the Overworld.

| | | |
| --- | --- | --- |
| Gold ingot | Ender pearl | Gold ingot |
| | Amethyst shard | |
| | Stick | |

**Before leaving home**, right-click your tamed dragon with the staff to bind it. Repeat on another dragon to switch the link. If you have exactly one known dragon, an unbound staff can find it automatically. After upgrading an old world, visit the dragon once or bind it directly so the world can record its location.

**After changing dimensions**, dismount, find open ground and right-click the air. Keep the staff in hand for about two seconds while the gate opens 20 blocks away. Your dragon leaves the old dimension, appears at the gate and approaches you. Hatchlings that cannot fly need safe ground. Switching items, walking away or leaving the dimension interrupts the ritual.

The staff does not teleport a dragon across the same dimension. Cross into another dimension to call again. A passenger, leash, unavailable dimension, obstructed path or server travel veto may prevent a transfer. The world remembers the dragon’s UUID and last chunk. A temporary ticket loads that chunk if needed. The staff never creates a replacement from a stored copy.

**Flight XP** is now 3 per 200 horizontal blocks. Existing XP and recorded distance are preserved. Your fraction of the next award carries over from 1.1.1. Combat XP is unchanged.

## Levels and skills

Existing dragons start at level 1 with one point. Old kills and trips do not count retroactively. A personal monster kill awards 8 XP plus one fifth of the monster’s maximum health rounded down, capped at 100. When the owner defeats a monster, the mount or nearest eligible standing dragon within 16 blocks receives half. Flying 200 horizontal blocks with the owner adds 3 XP. The first level-up costs 30 XP and each subsequent one costs 5 more. The cap is 7,350 XP at level 50.

One rank costs one point. Each skill has ten ranks. **Claws** adds 1 adult attack damage, **Scales** adds 1 armor, **Heart** adds 5 adult HP, **Wings** adds 3% flight speed, **Healing** restores 0.2 HP per second after ten seconds out of combat, and **Instinct** adds three percentage points to critical hit chance against monsters. Growing dragons receive scaled health and attack bonuses. Changing maximum health preserves the current health fraction.

| Level | First choice | Second choice |
| --- | --- | --- |
| 10 | Harvest • heal 4 HP per personal monster kill | Guardian • take 20% less eligible damage at half health or below |
| 25 | Onslaught • 40% extra damage against full-health monsters | Tailwind • 15% extra flight speed |
| 40 | Storm Eye • critical hits deal double damage instead of 1.5× | Safe Haven • restore an extra 1.5 HP per second when ordered to sit out of combat |

## Combat abilities

Pay the listed items once for each rank. Hover an ingredient to identify it. Use ordinary items without custom NBT in the main inventory or hotbar. Even creative mode checks ingredients. Backpacks and the offhand do not count. A skill reset does not refund materials or erase abilities.

At rank I a standing, unmounted dragon can use equipped abilities in combat. Rank II lets its owner cast from the saddle with any item in either hand. Rank III doubles the relevant base values, including range, damage, effect power and duration, without shortening cooldowns. Each ability keeps its cooldown when unequipped. A shared 1.2-second delay prevents back-to-back casts.

| Ability | Levels I / II / III | Cooldown | Base effect |
| --- | --- | --- | --- |
| Оглушительный рёв • Stunning Roar | 1 / 8 / 23 | 28 s | Slowness IV and Weakness I for 20 s within 10 blocks |
| Огненное дыхание • Fire Breath | 4 / 12 / 26 | 8 s | 9 damage and 5 s of fire, up to 10 blocks |
| Ледяное дыхание • Frost Breath | 6 / 15 / 28 | 10 s | 8 damage, 8 s of Slowness III and freezing, up to 10 blocks |
| Благословение • Dragon’s Blessing | 8 / 17 / 32 | 35 s | Regeneration II for 10 s for the dragon, nearby players and friendly creatures within 10 blocks |
| Магический шар • Arcane Orb | 10 / 20 / 36 | 16 s | Seeks a visible target within 32 blocks, 10 damage, Weakness I for 120 s and Poison I for 20 s |
| Взрывной шар • Explosive Orb | 12 / 24 / 40 | 14 s | Travels up to 36 blocks. Up to 14 damage within 4 blocks on impact. Can break blocks. |

Select a learned combat ability, then click a slot. Click the same slot again to unequip. Assigning an ability to the other occupied slot swaps the two. When mounted, an equipped rank II or III ability takes priority over its normal attack or use action, including during cooldown. Clear the matching slot to use the item normally. A rank I slot keeps normal item controls. The purple marker identifies a visible target for Arcane Orb. Walls block targeting and projectiles. Immunities, armor and other mods can affect results.

## Known limitations

- English and Russian menus follow the game language. Text from other mods uses their own translations.
- Tested in single-player with an integrated server. For multiplayer testing, use the same versions on the server and all participating clients. Version 1.3.0 uses network protocol 5. Upgrade clients and server together.
- The blast can damage terrain and neutral animals. Always test your server's [protection settings](configuration.md) before enabling it around valuable builds.
- Before completely uninstalling, empty your dragon’s storage, then reset and apply each dragon’s skills to remove the persistent max-health modifier. Close the game and back up your world before changing JARs.
