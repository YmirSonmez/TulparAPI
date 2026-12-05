# Clan API

TulparClan's clans, their members and roles, alliances, the clan bank and clan war matches. Available while
TulparClan's `clan-core` module is enabled; the relation, bank and war methods give empty answers when those modules
are turned off.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-clan-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparClan]
```

## Getting the API

```java
ClanApi.find().ifPresent(clans -> ...);   // optional
ClanApi clans = ClanApi.get();            // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.clan`, events in `com.tulparmc.api.clan.event`.

## Methods

Every method reads TulparClan's memory: cheap, callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `clan(long clanId)` | `Optional<Clan>` | By id |
| `clan(String reference)` | `Optional<Clan>` | By name or tag (case-insensitive) or public id: what a player types |
| `clans()` | `List<Clan>` | Every clan |
| `clanOf(UUID playerId)` | `Optional<Clan>` | The player's clan |
| `member(UUID playerId)` | `Optional<ClanMember>` | The player's clan, role and join time |
| `members(long clanId)` | `List<ClanMember>` | Leader first, then by role and join time |
| `sameClan(UUID, UUID)` | `boolean` | Both players in the same clan |
| `areAllies(long, long)` | `boolean` | Clans are allies; `false` for a clan and itself, or with `clan-relations` off |
| `areFriendly(UUID, UUID)` | `boolean` | Same clan or allied clans: the "don't hurt them" check |
| `bankBalance(long clanId)` | `Optional<BigDecimal>` | Empty with no such clan or `clan-bank` off |
| `isInWarMatch(UUID playerId)` | `boolean` | Fighting in a clan war match now; `false` with `clan-war` off |

## Values

### `Clan`

| Component | Type | Meaning |
|---|---|---|
| `id` | `long` | Stable id, never reused |
| `publicId` | `UUID` | Stable id that is safe to show or send elsewhere (web, Discord) |
| `name` | `String` | Display name |
| `tag` | `String` | Short tag shown in chat and above heads |
| `leaderId` | `UUID` | The leader |
| `description` | `String` | Set by players; `""` when none |
| `openRecruitment` | `boolean` | Anyone may join without an invite |
| `friendlyFire` | `boolean` | Members can hurt each other |
| `memberCount` | `int` | Members, the leader included |
| `createdAt` | `Instant` | When it was founded |

### `ClanMember`

| Component | Type | Meaning |
|---|---|---|
| `clanId` | `long` | The clan |
| `playerId` | `UUID` | The player |
| `role` | `ClanRole` | Their role |
| `joinedAt` | `Instant` | When they joined |

### `ClanRole`

`LEADER`, `OFFICER`, `MODERATOR`, `MEMBER` (highest first). `role.isAbove(other)` compares two roles.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `ClanCreateEvent` | A clan was founded; `clan()` | async | no |
| `ClanDisbandEvent` | A clan was disbanded; `clan()`, `actor()` (empty when the server did it), `reason()` | async | no |
| `ClanMemberJoinEvent` | A player joined a clan; `clanId()`, `playerId()` | async | no |
| `ClanMemberLeaveEvent` | A player left or was kicked; `clanId()`, `playerId()`, `kicked()` | async | no |

## Examples

**No damage between clan mates and allies**

```java
@EventHandler(ignoreCancelled = true)
public void onHit(EntityDamageByEntityEvent event) {
    if (event.getEntity() instanceof Player victim && event.getDamager() instanceof Player attacker) {
        ClanApi.find()
                .filter(clans -> clans.areFriendly(attacker.getUniqueId(), victim.getUniqueId()))
                .ifPresent(clans -> event.setCancelled(true));
    }
}
```

**A placeholder with the clan tag**

```java
String tag = ClanApi.find()
        .flatMap(clans -> clans.clanOf(player.getUniqueId()))
        .map(Clan::tag)
        .orElse("");
```

**Announce new clans on Discord**

```java
@EventHandler
public void onCreate(ClanCreateEvent event) {
    discord.send("New clan: " + event.clan().name() + " [" + event.clan().tag() + "]");   // async: no Bukkit calls here
}
```
