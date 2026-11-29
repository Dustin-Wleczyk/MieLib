# MieLib for NeoForge 26.3

**Unofficial port for Minecraft 26.3, NeoForge 26.3.0.98 through 26.3.0.102 and Java 25.** All credit for the original project goes to its original owners, authors and credited contributors. [Original project](https://github.com/xm1221/MieLib) · [Pinned source and original notices](https://github.com/xm1221/MieLib/tree/57f6a6f1903e0c0db5a92ba5fd952f26f1a8dbf3)

Please do not open pull requests here. Send proposed upstream changes to the original project under its contribution rules. Report problems specific to this port in this fork’s issue tracker when enabled.

## Build and install

From a local checkout of the neoforge-26.3 branch, use a Java 25 JDK and the wrapper in port/. The first build downloads ordinary Gradle and NeoForge dependencies.

Set HEXPORT_MAVEN to the absolute path of the extracted internal foundation kit’s maven/ directory, or place the exact files in port/.local-maven/. The build verifies their SHA-256 hashes against the [input lock](port/dependency-lock.json). The six-file input pin uses the historical HexPort compile build, the original Architectury provider, and the original Cloth Config provider. The former is currently an internal build input. [Architectury publisher](https://modrinth.com/mod/architectury-api/version/dZ7iNvS4) · [Cloth Config publisher](https://www.curseforge.com/minecraft/mc-mods/cloth-config/files/8952995)

```sh
cd port
./gradlew "-PhexLocalMaven=${HEXPORT_MAVEN:?Set HEXPORT_MAVEN to the extracted maven directory}" :neoforge:jar
```

In PowerShell, run `cd port` followed by `.\gradlew.bat "-PhexLocalMaven=$env:HEXPORT_MAVEN" :neoforge:jar`. The gameplay mod JAR is under `port/neoforge/build/libs/`. Hex Casting 1.0.0 or later, Kotlin for Forge 6.4.0 or later, Architectury API 22.0.5 or later and Cloth Config 26.3.159 or later. Its privately staged compile base is Hex Casting 1.0.0+26.3.r34.e4eb6b46ee9b.

The source checkout retains the original license files and credits. The gameplay JAR includes its project notice. [Port build notes](port/README.md) · [Build provenance](port/PORT-SOURCE.json)

## Original upstream documentation

# MieLib

[![powered by hexdoc](https://img.shields.io/endpoint?url=https://hexxy.media/api/v0/badge/hexdoc?label=1)](https://github.com/hexdoc-dev/hexdoc)

A lib for hex-addons
