# Botarium (Unofficial Fabric 1.21.1 Port)

This is an unofficial Fabric port of Botarium 2.3.4 for Minecraft 1.21.1. It retains the `botarium` mod ID and API expected by dependent mods. Do not install it alongside another Botarium build in the same game instance.

## Compatibility

- Minecraft 1.21.1
- Fabric Loader 0.15.11 or newer
- Fabric API
- Java 21 or newer

Install this library on the client and server when a dependent mod requires it.

## Attribution and license

Botarium was created by Terrarium Earth, CodexAdrian, ThatGravyBoat, and Alex Nijjar. This port is based on the MIT-licensed [upstream source](https://github.com/terrarium-earth/Botarium/tree/1.20.1) at commit `c9568ec4601dc07095e36eaaf42d77687cd2b639`. The upstream MIT license and copyright notice are retained in `LICENSE.md` and included in the distributable JAR as `META-INF/LICENSE.md`. This unofficial port is independent and is not affiliated with or endorsed by the original authors.

Port source: [JustHari01/Botarium-1.21.1-Fabric-Port](https://github.com/JustHari01/Botarium-1.21.1-Fabric-Port)

Project icon: [512×512 PNG](project-icon-512.png), with the same icon included in the mod JAR.

## Build

Run `gradlew :fabric:remapJar` with a Java 21 JDK. The distributable JAR is written to `fabric/build/libs/`.

AI assistance was used to adapt the source code for Minecraft 1.21.1, create the custom project icon, and prepare this port's documentation.
