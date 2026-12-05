# Duels API

TulparDuels' matches and players' fights: who is in a match right now, the match's players, each player's statistics
and ELO rating per mode, and the events when a fight starts and ends. The match methods are available while
TulparDuels' `match` module is enabled; the statistics and rating methods also need its `stats` module.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-duels-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparDuels]
```

## Getting the API

```java
DuelsApi.find().ifPresent(duels -> ...);   // optional
DuelsApi duels = DuelsApi.get();           // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.duels`, events in `com.tulparmc.api.duels.event`.

## Methods

Every method reads TulparDuels' memory: cheap, callable from any thread. A player's statistics are loaded when they
join and dropped some time after they leave, so an offline player may get an empty answer.

| Method | Returns | Notes |
|---|---|---|
| `matchOf(UUID playerId)` | `Optional<DuelMatch>` | The match the player is in, from the arena being prepared until they are home; empty while queued |
| `isInDuel(UUID playerId)` | `boolean` | The same as `matchOf(playerId).isPresent()` |
| `matches()` | `List<DuelMatch>` | Every match in progress |
| `modes()` | `List<String>` | The ids of the modes players can fight in, in menu order |
| `stats(UUID playerId, String mode)` | `Optional<DuelStats>` | Totals in a mode; empty when not in memory, zeros for a mode never played |
| `rating(UUID playerId, String mode)` | `Optional<DuelRating>` | ELO in a mode; empty when not in memory or no ranked fight there yet |

## Values

### `DuelMatch`

| Component | Type | Meaning |
|---|---|---|
| `id` | `UUID` | The match's id |
| `mode` | `String` | The mode id |
| `kit()` | `Optional<String>` | The server kit's id; empty when the players fight with their own inventory |
| `ranked` | `boolean` | Whether the players asked for a ranked match |
| `started` | `boolean` | Whether the fight has begun (false during the countdown) |
| `players` | `List<UUID>` | Every player in the match |

### `DuelStats`

| Component | Type | Meaning |
|---|---|---|
| `wins` | `int` | Matches won |
| `losses` | `int` | Matches lost |
| `draws` | `int` | Matches drawn |
| `kills` | `int` | Players eliminated |
| `deaths` | `int` | Times eliminated |
| `streak` | `int` | Wins in a row now (a draw keeps it, a loss ends it) |
| `bestStreak` | `int` | The longest run of wins in a row |

### `DuelRating`

| Component | Type | Meaning |
|---|---|---|
| `rating` | `int` | The current ELO rating |
| `games` | `int` | Ranked matches the rating is based on |
| `peak` | `int` | The highest rating reached in the mode |

### `DuelOutcome`

`WIN`, `DRAW`, `FORFEIT` (a player gave up or left), `TIMEOUT` (the time limit decided it), `VOID` (staff voided it),
`ABORTED` (called off after the fight began: an error, a lost arena, a shutdown; nothing counts).

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `DuelStartEvent` | The fight began (the countdown is over); `matchId()`, `mode()`, `kit()`, `players()` | server | no |
| `DuelEndEvent` | A match that had begun is over and its players are home; `matchId()`, `mode()`, `kit()`, `ranked()`, `players()`, `winners()`, `losers()`, `outcome()` | server | no |

`DuelEndEvent` is not fired for a match that was called off before its fight began. Winners and losers are empty for a
draw, a void or an aborted match.

## Examples

**Show the match a player is in**

```java
DuelsApi.find().flatMap(duels -> duels.matchOf(player.getUniqueId())).ifPresent(match -> {
    player.sendMessage("Your " + match.mode() + " match: " + match.players().size() + " players");
});
```

**A placeholder with the ranked rating**

```java
String elo = DuelsApi.find()
        .flatMap(duels -> duels.rating(player.getUniqueId(), "classic"))
        .map(rating -> String.valueOf(rating.rating()))
        .orElse("-");
```

**Reward the winners of a ranked match**

```java
@EventHandler
public void onEnd(DuelEndEvent event) {
    if (event.ranked() && event.outcome() == DuelOutcome.WIN) {
        for (UUID winner : event.winners()) {
            rewards.give(winner);   // the event is on the server thread: Bukkit calls are fine here
        }
    }
}
```
