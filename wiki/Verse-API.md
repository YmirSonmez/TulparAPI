# Verse API

TulparVerse's extra worlds: each one is defined by its own file. Read which worlds are managed, their spawn and their
settings (fixed time, weather, difficulty), and regenerate a managed world with a new seed. Available while TulparVerse
is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-verse-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparVerse]
```

## Getting the API

```java
VerseApi.find().ifPresent(verse -> ...);   // optional
VerseApi verse = VerseApi.get();           // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.verse`, events in `com.tulparmc.api.verse.event`.

## Methods

The reads come from memory and can be called from any thread. `regenerate` does its work on the server thread, and its
future completes there too.

| Method | Returns | Notes |
|---|---|---|
| `isManaged(String worldName)` | `boolean` | TulparVerse has a file for the world and it is not the main world: `regenerate` works on it |
| `world(String worldName)` | `Optional<ManagedWorld>` | The world's settings from its file; empty when there is no file |
| `worlds()` | `List<ManagedWorld>` | Every world with a file, sorted by name |
| `spawn(String worldName)` | `Optional<Location>` | The spawn set for the world, else the world's own. Empty when there is no file or the world is not loaded |
| `regenerate(String worldName)` | `CompletableFuture<World>` | Regenerates with a random seed (see below) |
| `regenerate(String worldName, long seed)` | `CompletableFuture<World>` | Rebuilds the world with `seed`. Keeps its settings, records the seed in its file, and sends the players inside to the hub world first. Fails with `WorldRegenerationException` when the world cannot be regenerated |

## Values

### `ManagedWorld`

| Component | Type | Meaning |
|---|---|---|
| `name` | `String` | The world's name, which is also its file's name |
| `environment` | `World.Environment` | `NORMAL`, `NETHER` or `THE_END` |
| `managed` | `boolean` | `regenerate` works on it: false for the main world |
| `loaded` | `boolean` | The world is loaded right now |
| `seed` | `OptionalLong` | The seed the world was made or last regenerated with; empty when its file has none yet |
| `fixedTime` | `OptionalLong` | The time of day it is held to, 0 to 23999; empty when time runs as in vanilla |
| `weather` | `WorldWeather` | The weather it is held to |
| `difficulty` | `Difficulty` | `PEACEFUL`, `EASY`, `NORMAL` or `HARD` |
| `hardcore` | `boolean` | Players who die become spectators |
| `pvp` | `boolean` | Players can hurt each other |

### `WorldWeather`

`DYNAMIC` (changes as in vanilla), `CLEAR`, `RAIN`, `THUNDER`.

### `WorldRegenerationException`

The failure of `regenerate(String, long)`. The future completes with it; once it has been chained on, it arrives wrapped
in a `CompletionException`. `worldName()` names the world and `reason()` says why:

| `RegenerationFailure` | Meaning |
|---|---|
| `NOT_MANAGED` | TulparVerse has no file for the world |
| `MAIN_WORLD` | It is the server's main world, which is never regenerated |
| `NOT_LOADED` | The world is not loaded; load it first |
| `GENERATOR_MISSING` | The world's generator plugin is not installed |
| `UNSUPPORTED` | The server cannot regenerate worlds at run time (Folia) |
| `FAILED` | Something else went wrong; the exception's cause says what |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `WorldRegeneratedEvent` | A managed world was regenerated, from the API or `/verse regenerate`; `world()`, `seed()` | server thread | no |

## Examples

**Reset an arena every night, and log failures**

```java
VerseApi.find().ifPresent(verse -> verse.regenerate("arena")
        .exceptionally(error -> {
            getLogger().warning("Arena reset failed: " + error.getMessage());
            return null;
        }));
```

**Send a player to a world's spawn**

```java
VerseApi.find()
        .flatMap(verse -> verse.spawn("minigames"))
        .ifPresent(player::teleport);
```

**React to a regenerated world**

```java
@EventHandler
public void onRegenerated(WorldRegeneratedEvent event) {
    getLogger().info(event.world().getName() + " now has seed " + event.seed());
}
```
