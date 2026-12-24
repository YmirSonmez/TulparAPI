# Getting Started

## 1. Add the dependency

Every Tulpar plugin has its own API module. Add the ones you use as `compileOnly`: the server already has them
(TulparBootstrap carries every API module), so never shade them into your jar.

**Gradle**

```groovy
repositories {
    maven { url = 'https://repo.papermc.io/repository/maven-public/' }
    maven { url = 'https://jitpack.io' }
}

dependencies {
    compileOnly 'io.papermc.paper:paper-api:26.3.build.227-stable'
    compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-clan-api:1.0.0'
}
```

The API is built against Paper 26.3 (the lower bound) and also compile-checked against 26.4. Use `api-version: '26.3'` in your `plugin.yml`: it is the lower bound, and the plugin loads on 26.4 as well.

**Maven**

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.YmirSonmez.TulparAPI</groupId>
    <artifactId>tulpar-clan-api</artifactId>
    <version>1.0.0</version>
    <scope>provided</scope>
</dependency>
```

Each plugin's page lists its artifact id.

## 2. Declare the plugin in `plugin.yml`

The API classes live in TulparBootstrap; the plugin behind an API registers it when it enables. Load after both:

```yaml
depend: [TulparBootstrap]          # the API classes
softdepend: [TulparClan]           # optional: your plugin works without clans
# depend: [TulparBootstrap, TulparClan]   # required: your plugin needs clans
```

With `paper-plugin.yml`, add both under `dependencies.server` with `load: BEFORE`.

## 3. Get the API when you use it

```java
// Optional feature: nothing happens when TulparClan is missing or its module is off.
ClanApi.find().ifPresent(clans -> ...);

// Required feature: throws ApiUnavailableException when it is missing.
ClanApi clans = ClanApi.get();
```

**Do not keep the API in a field.** A Tulpar plugin re-registers its API when an admin reloads it or turns a module
off and on; a kept instance would then talk to the old, closed one. A lookup is a cheap map read.

`TulparApi.find(Type.class)` / `TulparApi.get(Type.class)` / `TulparApi.isAvailable(Type.class)` (module
`tulpar-api`) do the same for any API type.

## 4. Listen to events

Tulpar events are ordinary Bukkit events:

```java
public final class ClanWelcome implements Listener {

    @EventHandler
    public void onJoin(ClanMemberJoinEvent event) {
        // Fired off the server thread: go back to it before touching a player.
        Bukkit.getScheduler().runTask(plugin, () -> {
            Player player = Bukkit.getPlayer(event.playerId());
            if (player != null) {
                player.sendMessage("Welcome to your new clan!");
            }
        });
    }
}
```

Each event's javadoc and wiki table say which thread fires it; `event.isAsynchronous()` tells you at run time.

## 5. Rules every API follows

| Rule | Meaning |
|---|---|
| Snapshots | Records and lists you get are immutable copies of the state when you asked. Ask again for fresh data. |
| No `null` | Lookups return `Optional`; collections are empty, never `null`. |
| Cheap reads | Methods that return a value directly read memory and can be called from any thread, unless their javadoc says otherwise. |
| Futures | A method returning `CompletableFuture` works off the server thread; its callbacks run on another thread. |
| Ids | Players are `UUID`s. Entities of a plugin (clans, warps, shops) have an id that stays the same for their whole life. |

Next: pick a plugin in the sidebar, or read [Versioning](Versioning).
