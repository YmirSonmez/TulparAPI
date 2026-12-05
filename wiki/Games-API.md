# Games API

TulparGames' games: the chat and objective rounds that everyone may join, math rounds, the wagered 1v1 duels (coinflip,
dice duel), the jackpot and the slots. The API tells which games are on, which round is running, whether a player is in a
wagered duel, and announces starts, ends and wins. Available while TulparGames is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-games-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparGames]
```

## Getting the API

```java
GamesApi.find().ifPresent(games -> ...);   // optional
GamesApi games = GamesApi.get();           // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.games`, events in `com.tulparmc.api.games.event`.

Round games (chat, math, objective, competition) are open to everyone on the server, so no player is "in" one:
`activeRound()` says which one is running. A player is in a game while they are in a wagered duel. Reading is from
TulparGames' memory: cheap, callable from any thread.

## Game ids

| Id | Game | Module |
|---|---|---|
| `trivia`, `geography`, `truefalse`, `riddle`, `emoji`, `clickhere`, `hoverword`, `scramble`, `missingletter`, `numberguess`, `reverse`, `reaction`, `randomtext` | Chat games (plus the question banks of the chat module) | Chat |
| `math` | Math | Math |
| `hunt`, `mine`, `place`, `fish`, `eat`, `craft` | Objective rounds: first to the target count | Objective |
| `mostmined`, `mostplaced`, `mostmilked`, `mostsheared`, `mostcrafted` | Competition rounds: most by the time the round ends | Objective |
| `coinflip` | Coinflip duel (wagered) | Coinflip |
| `diceduel` | Dice duel (wagered) | Dice duel |
| `jackpot` | Jackpot | Jackpot |
| `slots` | Slots | Slots |

## Methods

| Method | Returns | Notes |
|---|---|---|
| `availableGames()` | `List<String>` | Ids switched on: round types enabled in their module, duel and gambling modules on |
| `isAvailable(String)` | `boolean` | Whether the id is in `availableGames()` |
| `activeRound()` | `Optional<ActiveRound>` | The round game running now and its seconds left |
| `gameOf(UUID)` | `Optional<String>` | The wagered duel the player is in (its id), from acceptance to result |
| `isInGame(UUID)` | `boolean` | Whether the player is in a wagered duel |

## Values

### `ActiveRound`

| Component | Type | Meaning |
|---|---|---|
| `gameId` | `String` | The round game's id |
| `secondsRemaining` | `long` | Seconds before the round times out |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `GameStartEvent` | A round was announced (`players()` empty) or a duel was accepted (`players()` the two duellists) | server thread | no |
| `GameWinEvent` | A player won and was paid; `playerId()`, `reward()`, `currency()` (`""` for the default) | server thread, or the chat thread for a chat answer | no |
| `GameEndEvent` | A game ended: a round won, timed out or stopped; a duel resulted; `winner()` is empty for a tie, a timeout or a stop | server thread, or the chat thread for a chat answer | no |

Order for a win: `GameWinEvent`, then `GameEndEvent`. Use `isAsynchronous()` on the event when a listener must know which
thread it is on. A staff stop of a round fires `GameEndEvent` with no winner; a round replaced by a forced start ends first.

## Examples

**Keep players out of duels**

```java
@EventHandler(ignoreCancelled = true)
public void onTeleport(PlayerTeleportEvent event) {
    GamesApi.find()
            .filter(games -> games.isInGame(event.getPlayer().getUniqueId()))
            .ifPresent(games -> event.getPlayer().sendMessage("You cannot leave while you are in a duel."));
}
```

**Count wins for your own statistics**

```java
@EventHandler
public void onWin(GameWinEvent event) {
    if (event.gameId().equals("coinflip")) {
        stats.add(event.playerId(), "coinflip-wins", 1);   // async when the answer came from chat: no Bukkit calls here
    }
}
```

**Show the running round in a scoreboard**

```java
String line = GamesApi.find()
        .flatMap(GamesApi::activeRound)
        .map(round -> round.gameId() + " (" + round.secondsRemaining() + " s)")
        .orElse("No round");
```
