# Rankup API

TulparRankup's rank ladder: the ranks in the order of its LuckPerms track, a player's current and next rank with the
requirements of the next one, and the rankup itself. Available while TulparRankup's `rankup-core` module is enabled.
The ladder and the ranks come from LuckPerms, so the methods need LuckPerms installed; without it they answer empty.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-rankup-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparRankup, LuckPerms]
```

## Getting the API

```java
RankupApi.find().ifPresent(ranks -> ...);   // optional
RankupApi ranks = RankupApi.get();          // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.rankup`, events in `com.tulparmc.api.rankup.event`.

## Methods

The reads use LuckPerms' cache and the configured ladder: cheap, callable from any thread. `rankup` changes the player
and must be called on the server thread.

| Method | Returns | Notes |
|---|---|---|
| `currentRank(UUID playerId)` | `Optional<Rank>` | The highest ladder rank the player is assigned. Empty when they have none, or LuckPerms has not loaded them |
| `nextRank(UUID playerId)` | `Optional<Rank>` | The rank they can attempt next, with its requirements. Empty at the top, for an operator, or when offline |
| `ladder()` | `List<Rank>` | Every rank, lowest first |
| `rank(String groupName)` | `Optional<Rank>` | The ladder rank of a LuckPerms group (case-insensitive) |
| `rankup(Player player)` | `RankupResult` | Runs the whole rankup: requirements, payment, promotion, rewards. Server thread only |

## Values

### `Rank`

| Component | Type | Meaning |
|---|---|---|
| `groupName` | `String` | The LuckPerms group this rank is; its identity |
| `displayName` | `String` | Name shown to players, in the server's source language; the group name when none is set |
| `position` | `int` | Place on the ladder, `0` for the lowest |
| `requirements` | `List<RankRequirement>` | What the player must have to rank up to this rank; empty when it is free |

### `RankRequirement`

| Component | Type | Meaning |
|---|---|---|
| `type` | `RankRequirementType` | What it is about |
| `amount` | `double` | How much is needed: money, items, a PlaceholderAPI threshold or levels, by `type` |
| `displayName` | `String` | Its name in the source language; `""` when none |

### `RankRequirementType`

`CURRENCY` (money, paid on rankup), `ITEM` (items, taken on rankup), `PAPI_NUMERIC` (a placeholder value, only checked),
`XP_LEVEL` (experience levels).

### `RankupResult`

`SUCCESS` (promoted), `NO_RANK_AVAILABLE` (top of the ladder or an operator), `FAILED_REQUIREMENTS` (a requirement is
not met), `FAILED_DEDUCTION` (a payment could not be taken), `FAILED_PROMOTION` (LuckPerms did not apply the promotion).
Every failure after a payment gives back what was taken.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `RankupEvent` | A player was promoted and the rewards were granted; `playerId()`, `from()` (empty for a first rank), `to()` | server thread | no |

## Examples

**Show the next rank and its price in a scoreboard line**

```java
String line = RankupApi.find()
        .flatMap(ranks -> ranks.nextRank(player.getUniqueId()))
        .map(next -> next.displayName() + " (" + next.requirements().size() + " requirements)")
        .orElse("Max rank");
```

**Rank up from an NPC click**

```java
RankupApi.get().rankup(player);   // on the server thread; the result says what happened
```

**Announce every rankup**

```java
@EventHandler
public void onRankup(RankupEvent event) {
    String from = event.from().map(Rank::displayName).orElse("-");
    Bukkit.broadcastMessage(event.to().displayName() + " rank! (" + from + " -> " + event.to().groupName() + ")");
}
```
