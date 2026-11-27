# AutoPins

Client-side Minecraft addon for NeoForge 1.21.1 that automatically creates and removes JourneyMap waypoints for portals (and later machines).

This starter was generated from the official NeoForge 1.21.1 ModDevGradle MDK:
https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle

The Minecraft mappings included by the MDK are covered by Mojang's mapping license:
https://github.com/NeoForged/NeoForm/blob/main/Mojang.md

The MDK template files retain their original notices in `TEMPLATE_LICENSE.txt`.
AutoPins' own source is MIT (see `LICENSE`).

The JourneyMap API is a compile-only dependency. Its license is All Rights Reserved with limited rights:
https://github.com/TeamJM/journeymap-api/blob/1.21.1_2.0.0/docs/license.md
Do not shade or copy `journeymap.*` classes into the published JAR.

## Requirements

- JDK 21
- JourneyMap for 1.21.1 NeoForge, which implements API `2.0.0-1.21.1`, to actually see waypoints in-game
- Official API howto: https://github.com/TeamJM/journeymap-api/blob/1.21.1_2.0.0/docs/howto.md

## Gradle coordinates (verified)

- Repository: `https://maven.blamejared.com`
- Artifact: `info.journeymap:journeymap-api-neoforge:2.0.0-1.21.1`

To test in `runClient`, drop a JourneyMap 1.21.1 NeoForge JAR into `run/client/mods/` (create the folder if needed), as described in the JourneyMap API howto. Do not add JourneyMap as a published dependency.

## Build and run

```bash
./gradlew build
./gradlew runClient
```

## Package / ids

- modid: `autopins`
- package: `dev.ascraft.autopins`
- plugin class (do not reference it from other classes): `dev.ascraft.autopins.plugin.AutoPinsJourneyMapPlugin`
