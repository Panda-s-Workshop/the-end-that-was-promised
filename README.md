# The End That Was Promised

[![Build](https://github.com/Panda-s-Workshop/the-end-that-was-promised/actions/workflows/build.yml/badge.svg)](https://github.com/Panda-s-Workshop/the-end-that-was-promised/actions/workflows/build.yml)

A Minecraft 26.4.1 mod for NeoForge (26.4.1.5-beta) and Fabric (Fabric API 0.170.1), Java 25, with GeckoLib 5.6 on both.
**[Website](https://panda-s-workshop.github.io/the-end-that-was-promised/)**. **[CurseForge](https://www.curseforge.com/minecraft/mc-mods/the-end-that-was-promised)**.
The version for Minecraft 26.3 is on the branch `26.3`. [What changed](CHANGELOG.md)

Step through the portal into a living End, not a boss room. The **Ancients** built the End Cities and left the
dimension half finished. Cross a living outer End of thirteen new biomes, wake their constructs, break the three seals
their guardians keep, and end it with the dragon.

## Build and run

JDK 25 is pinned in `gradle.properties` (`org.gradle.java.home`). CI overrides it.

```bash
./gradlew build
```

```bash
./gradlew :neoforge:runGameTestServer
```

- `build` writes `neoforge/build/libs/promisedend-<version>-neoforge.jar` and
  `fabric/build/libs/promisedend-<version>-fabric.jar`. Both need GeckoLib; the Fabric jar also needs Fabric API.
- `./gradlew :<loader>:runServer -PendServerCheck` starts a dedicated server that generates the End round x=300 and
  logs `[promisedend servercheck] PASS` or `FAIL` for the Shattered Rim there.
- The dev servers listen on port 25612.

License: All Rights Reserved.
