# MieLib for NeoForge 26.3

This is an unofficial Minecraft 26.3 port. Credit for the original project belongs to xm1221 and the original contributors. MieHex uses this library. To support the original project or propose an upstream change, visit its repository and follow the owners’ contribution guidelines. Please do not open pull requests against this port. [Original project](https://github.com/xm1221/MieLib) · [Source revision used by the port](https://github.com/xm1221/MieLib/tree/57f6a6f1903e0c0db5a92ba5fd952f26f1a8dbf3)

## Build the gameplay JAR

Use JDK 25. From the directory containing this README and the port’s `settings.gradle`, run the Gradle wrapper. The first build downloads tools and dependencies.

Before building, populate `.local-maven/` at the Gradle root with the six files in [the checksum manifest](build-inputs.sha256), keeping their Maven directory structure. They are the JAR and POM for Hex Casting `1.0.0+26.3.r34.e4eb6b46ee9b`, Architectury NeoForge `22.0.5`, and Cloth Config CurseMaven file `8952995`. The internal workspace supplies these files. On macOS or Linux, verify them with `shasum -a 256 -c build-inputs.sha256`. The Hex Casting compile pin predates the base in the gameplay pack.

```sh
./gradlew :neoforge:jar
```

On Windows use `gradlew.bat :neoforge:jar`. The installable artifact is `neoforge/build/libs/mielib-neoforge-0.0.3+26.3.1.jar`.

## Test in Minecraft

The port requires Minecraft 26.3, NeoForge 26.3.0.98, Hex Casting 1.0.0 or later, Kotlin for Forge 6.4.0 or later, Architectury API 22.0.5 or later and Cloth Config 26.3.159 or later. The test pack uses the exact versions in its runtime lock. Put the gameplay JAR in a fresh profile’s `mods/` directory alongside its runtime dependencies. Use the same mod set on the dedicated server and connecting client when testing multiplayer.

## Notices

The port includes the project license in its gameplay JAR. [MIT notice](LICENSE)

## Build inputs from public sources

To prepare the locked dependencies from public sources, use the [Hex Casting bootstrap](https://github.com/Dustin-Wleczyk/HexMod/blob/neoforge-26.3/port/README.md#build-from-source) with this port and its producer checkouts. Pass its Maven directory to the documented wrapper command.
