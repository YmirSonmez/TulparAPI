# Envoys API

TulparEnvoys' envoy event: a single wave of supply crates dropped across the map for a while, which players open for
prizes. The API reads the running wave and its crates, starts a wave, and announces its start, its end and every crate
opened. Available while TulparEnvoys' `envoy` module is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-envoys-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparEnvoys]
```

## Getting the API

```java
EnvoyApi.find().ifPresent(envoys -> ...);   // optional
EnvoyApi envoys = EnvoyApi.get();           // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.envoys`, events in `com.tulparmc.api.envoys.event`.

## Methods

Every method reads TulparEnvoys' live crate state, which is not thread-safe: **call them on the server thread only.**

| Method | Returns | Notes |
|---|---|---|
| `activeEvent()` | `Optional<EnvoyEvent>` | The running wave: start, planned end, crates left unopened. Empty when none runs |
| `nextEventAt()` | `Optional<Instant>` | When the next automatic wave is due. Empty while a wave runs or the automatic schedule is off |
| `crates()` | `List<EnvoyCrate>` | The unopened crates of the running wave. Empty when none runs |
| `crateAt(Block block)` | `Optional<EnvoyCrate>` | The crate standing on `block`, if any |
| `startEvent()` | `boolean` | Starts a wave now, as `/envoy admin start` does. `false` when a wave already runs, no tier is configured or no drop spot was found |

## Values

### `EnvoyEvent`

| Component | Type | Meaning |
|---|---|---|
| `startedAt` | `Instant` | When the wave started |
| `endsAt` | `Instant` | Its planned end, the run time after the start; it can end earlier when every crate is opened |
| `cratesLeft` | `int` | Crates nobody has opened yet |

### `EnvoyCrate`

| Component | Type | Meaning |
|---|---|---|
| `location` | `Location` | The spot the crate stands on. A crate is drawn with packets, so this is not a block of the world |
| `tier` | `String` | The crate's tier id in the configuration; `""` when a reload removed the tier |
| `landed` | `boolean` | Whether it has landed; a falling crate cannot be opened yet |

### `EnvoyPrize`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The prize's id in the tier's configuration |
| `displayName` | `String` | The prize's name as the configuration writes it |

### `EnvoyEndReason`

`RUN_TIME_EXPIRED`, `ALL_CRATES_CLAIMED`, `ADMIN_STOPPED`, `SERVER_STOPPING`.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `EnvoyEventStartEvent` | A wave started; `starter()` (null when automatic or started by an admin), `crateCount()` (planned drop spots, not placed crates yet) | server thread, or a region thread when a player's flare starts it | no |
| `EnvoyEventEndEvent` | A wave ended, every crate removed; `reason()` | server thread, or a region thread when the last crate is opened | no |
| `EnvoyOpenEvent` | A player opened a crate and got its prizes; `player()`, `block()`, `tier()`, `prizes()` | the player's thread (server thread on Paper, a region thread on Folia) | no |

## Examples

**Announce a wave on Discord**

```java
@EventHandler
public void onStart(EnvoyEventStartEvent event) {
    String by = event.starter() == null ? "the schedule" : event.starter().getName();
    discord.send("Envoy wave started by " + by + ": " + event.crateCount() + " crates");   // async: no Bukkit calls here
}
```

**Count crate openings for your own statistics**

```java
@EventHandler
public void onOpen(EnvoyOpenEvent event) {
    stats.add(event.player().getUniqueId(), "envoy-crates-opened", 1);
}
```

**Show the unopened crates on a scoreboard line**

```java
String line = EnvoyApi.find()
        .flatMap(EnvoyApi::activeEvent)
        .map(wave -> wave.cratesLeft() + " envoy crates left")   // server thread only
        .orElse("No envoy wave");
```
