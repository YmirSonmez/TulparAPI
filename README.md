# TulparAPI

The public API of the Tulpar plugins for Paper. Hook into clans, punishments, duels, shops and the other Tulpar
plugins (and plug your own team plugin into AllPvpCore) from your own plugin, without depending on their internals.

- **Java 25, Paper 26.3 – 26.4**
- One small module per plugin (`tulpar-<plugin>-api`); interfaces, records and Bukkit events only
- Documentation: the [wiki](https://github.com/YmirSonmez/TulparAPI/wiki) (source in [`wiki/`](wiki/Home.md))

```groovy
repositories {
    maven { url = 'https://jitpack.io' }
}
dependencies {
    compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-clan-api:1.0.0'
}
```

```java
ClanApi.find()
        .flatMap(clans -> clans.clanOf(player.getUniqueId()))
        .ifPresent(clan -> player.sendMessage("Your clan: " + clan.name()));
```

Start with [Getting Started](wiki/Getting-Started.md).

## Building

```
./gradlew build                 # every module, with sources and javadoc jars
./gradlew publishToMavenLocal   # com.tulparmc.api:tulpar-<plugin>-api:<version> in ~/.m2
```

## License

[MIT](LICENSE)
