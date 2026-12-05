# Koth API

TulparKoth's king-of-the-hill rounds: the koth that is running now (its leader, progress and players), the weekly
schedule, the win board, and the events when a koth starts, its zone changes hands and it ends. Available while
TulparKoth is enabled. Only one koth runs at a time.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-koth-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparKoth]
```

## Getting the API

```java
KothApi.find().ifPresent(koths -> ...);   // optional
KothApi koths = KothApi.get();            // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.koth`, events in `com.tulparmc.api.koth.event`.

## Methods

Every method reads TulparKoth's memory: cheap, callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `active()` | `Optional<ActiveKoth>` | The running koth; empty between rounds and while its arena is being built |
| `kothIds()` | `List<String>` | Every configured koth id |
| `nextStart(String kothId)` | `Optional<Instant>` | When the koth starts next by its weekly schedule; empty for an unknown koth or one with no slots |
| `wins(UUID playerId, String kothId)` | `int` | Wins of a player in one koth; a blank `kothId` counts every koth |

## Values

### `ActiveKoth`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The koth's id, as configured |
| `name` | `String` | The display name |
| `mode` | `KothMode` | `CAPTURE` or `SCORE` |
| `leader()` | `Optional<UUID>` | The player holding the zone (capture) or leading the score (score); empty when nobody does |
| `progress` | `int` | Capture: seconds the leader has held the zone. Score: the leader's score |
| `secondsLeft` | `int` | Seconds until the time limit; `-1` without a time limit |
| `captureSecondsLeft` | `int` | Capture: seconds the leader still has to hold the zone; `-1` in score mode |
| `players` | `int` | Players inside the arena |
| `contested` | `boolean` | Two or more players are in the zone, so nobody can capture it |

### `KothMode`

`CAPTURE` (hold the zone for a set time alone), `SCORE` (score points in the zone; the highest score wins).

### `KothEndReason`

`CAPTURED` (zone captured), `TIMED_OUT` (time limit), `STOPPED` (staff stopped it), `ABORTED` (no result: arena lost,
error or server shutdown).

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `KothStartEvent` | A koth opened; `kothId()`, `name()`, `mode()`, `timeLimitSeconds()` (`-1` for none) | server | no |
| `KothCaptureChangeEvent` | The zone of a capture koth changed hands or was lost; `kothId()`, `previousCapturer()`, `capturer()` | server | no |
| `KothEndEvent` | A koth ended and is taken down; `kothId()`, `name()`, `mode()`, `reason()`, `winner()` (empty without prizes) | server | no |

`KothCaptureChangeEvent` fires when the leader changes, not every second. Score mode does not fire it.

## Examples

**Announce a capture on Discord**

```java
@EventHandler
public void onCapture(KothCaptureChangeEvent event) {
    event.capturer().ifPresent(id -> discord.send(Bukkit.getOfflinePlayer(id).getName() + " is capturing " + event.kothId()));
}
```

**A scoreboard line with the running koth**

```java
String line = KothApi.find()
        .flatMap(KothApi::active)
        .map(koth -> koth.name() + " (" + koth.players() + " inside)")
        .orElse("No koth");
```

**Count a koth win as an achievement**

```java
@EventHandler
public void onEnd(KothEndEvent event) {
    if (event.reason() == KothEndReason.CAPTURED) {
        event.winner().ifPresent(winner -> achievements.grant(winner, "koth-" + event.kothId()));
    }
}
```
