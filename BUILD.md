# Build Drakebond

Use JDK 17. The Gradle 8.8 wrapper downloads ForgeGradle 6.0.54, Minecraft Forge 47.4.20 and Dragon Mounts: Legacy through CurseMaven. A network connection is required the first time.

### Windows PowerShell

~~~powershell
.\gradlew.bat clean build
~~~

### macOS or Linux

~~~sh
./gradlew clean build
~~~

The distributable is `build/libs/drakebond-1.3.0.jar`. Use the reobfuscated JAR from the completed build. Never distribute the Minecraft development cache. `checkBalance` runs the standalone assertions in `src/test/java/Balance.java` during `build`. `runClient` starts the Forge development client.

## Release verification

1. Confirm that the JAR contains `META-INF/mods.toml`, the logo, both language dictionaries, the GPL license and `abilities.json`.
2. Install a single JAR in a fresh 1.20.1 Forge 47.4.20 profile with Dragon Mounts: Legacy 1.2.3-beta. Back up existing worlds before upgrading.
3. Switch between English and Russian. Open the five tabs with G, preview a preset, cancel it and confirm an upgrade.
4. Ride with food and an offhand item, then test both assigned rank II+ slots and confirm neither consumes the held items. Clear the secondary slot and check normal item use.
5. Craft the Dragon Gate Staff, bind the dragon and leave its chunk unloaded. Enter a second dimension, including a custom one if installed. Check the portal, approach, same-dimension refusal, identity, saddle, skills and return journey. Cancel the ritual by switching to another item and confirm the original is still present.
6. On a fresh dragon, fly 100 horizontal blocks with its owner and check that no flight XP has been granted. Reach 200 blocks and check for a single 3 XP award.
7. Load a dragon with six existing ranks. Purchase Pack Carrier and check 27, 54 and 108 storage slots. Verify both equipped abilities and item counts after each purchase. Test transfers, named and damaged items, out-of-range closure, dimension travel, save and reload, and a death in a disposable test world.
8. Export the exact tagged sources with the binary. Publish both together. Keep the integrated-server test scope clear in release notes.
