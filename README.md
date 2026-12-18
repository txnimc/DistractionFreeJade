# Distraction Free Jade

Hides Jade's tooltip unless you are crouching.

- Jade shows nothing while you walk around; hold sneak and the tooltip for what you are looking at appears.
- Look at the same block for 1.5 seconds and Jade fades in over 250 ms, without crouching.
- Uses the sneak key, so toggle-sneak works, and a low ceiling that forces the crouching pose does not count.
- While the tooltip is hidden, Jade also skips asking the server for its extra data.
- Client only. Needs Jade and TxniLib.

Settings are in `config/distraction_free_jade-client.toml` (needs TxniLib): Enabled (turns the whole mod on or off), Show After Staring, Stare Seconds (1.5), Fade In Millis (250).

Built from one source tree for Fabric, NeoForge and Forge across Minecraft versions with
[Stonecutter](https://stonecutter.kikugie.dev/). See
`dev/playtest/README.md` for the automated playtests.

| Minecraft | Loaders |
|---|---|
| 26.4.1 | Fabric, NeoForge |
| 26.1.2 | Fabric, NeoForge |
| 1.21.1 | Fabric, NeoForge |
| 1.20.1 | Fabric, Forge |

## Building

Needs JDK 25 for Gradle (other JDKs are downloaded as needed).

```
./gradlew dist          # all jars into dist/
./gradlew :26.4.1-fabric:runClient
```
