# Bans API

TulparBans' punishments across the network: bans, IP bans, mutes, IP mutes, kicks and warnings. It tells you what is
active against a player right now, lists their history, and announces punishments as they are issued, lifted or expire.
Available while TulparBans' `punishment` module is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-bans-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparBans]
```

## Getting the API

```java
BansApi.find().ifPresent(bans -> ...);   // optional
BansApi bans = BansApi.get();            // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.bans`, events in `com.tulparmc.api.bans.event`.

## Methods

The methods that answer "what is active" read TulparBans' memory: cheap, callable from any thread. `history` reads the
database and completes off the server thread.

| Method | Returns | Notes |
|---|---|---|
| `activeBan(UUID playerId)` | `Optional<Punishment>` | The active `BAN` or `IP_BAN` recorded against the account. The join gate also blocks an IP ban by address, so a player can be refused by a ban that is not on their account |
| `activeMute(UUID playerId)` | `Optional<Punishment>` | The active `MUTE` or `IP_MUTE` on the account. The chat gate also checks the player's address for an IP mute |
| `activePunishments(UUID playerId)` | `List<Punishment>` | Every active punishment on the account, any type. Kicks and warnings are never active |
| `history(UUID playerId)` | `CompletableFuture<List<Punishment>>` | Every punishment on the account, every status, newest first. Database read |

## Values

### `Punishment`

| Component | Type | Meaning |
|---|---|---|
| `id` | `UUID` | Unique, stable id |
| `type` | `PunishmentType` | What it does |
| `status` | `PunishmentStatus` | `ACTIVE` while it applies, otherwise `REVOKED` or `EXPIRED` |
| `targetId` | `UUID` | The punished player |
| `targetName` | `String` | Their name when it was issued |
| `targetIp` | `String` | The address an IP punishment blocks; `""` otherwise |
| `issuerName` | `String` | Who issued it; `""` when none |
| `issuerSource` | `String` | `STAFF`, `TRIAL`, `SYSTEM`, or `AUTO:<filter>` for a chat filter |
| `reason` | `String` | The reason; `""` when none |
| `silent` | `boolean` | Issued without a public announcement |
| `serverId` | `String` | The network server it was issued on |
| `issuedAt` | `Instant` | When it was issued |
| `expiresAt` | `Optional<Instant>` | When it ends; empty when permanent, and for kicks and warnings |
| `revokedBy` | `String` | Who lifted it; `""` unless revoked |
| `revokedAt` | `Optional<Instant>` | When it was lifted; empty unless revoked |
| `revokeReason` | `String` | Why it was lifted; `""` when none |

### `PunishmentType`

`BAN`, `IP_BAN`, `MUTE`, `IP_MUTE`, `KICK`, `WARN`.

### `PunishmentStatus`

`ACTIVE`, `REVOKED`, `EXPIRED` (also used for kicks and warnings, which never stay active).

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `PunishmentIssueEvent` | A punishment was issued on this server and saved; kicks and warnings included (status `EXPIRED`); `punishment()` | async | no |
| `PunishmentRevokeEvent` | A staff member lifted a punishment on this server and it was saved; `punishment()` (status `REVOKED`) | async | no |
| `PunishmentExpireEvent` | A punishment on this server ran out of time, saved by the periodic expiry check; `punishment()` (status `EXPIRED`) | async | no |

Changes made on other servers of the network are not announced by these events.

## Examples

**No chatting while muted**

```java
@EventHandler(ignoreCancelled = true)
public void onChat(AsyncChatEvent event) {
    BansApi.find().flatMap(bans -> bans.activeMute(event.getPlayer().getUniqueId()))
            .ifPresent(mute -> {
                event.setCancelled(true);
                event.getPlayer().sendMessage("Muted: " + mute.reason());
            });
}
```

**Announce bans on Discord**

```java
@EventHandler
public void onIssue(PunishmentIssueEvent event) {
    Punishment punishment = event.punishment();
    if (punishment.silent() || punishment.type() != PunishmentType.BAN) {
        return;
    }
    discord.send(punishment.targetName() + " was banned: " + punishment.reason());   // async: no Bukkit calls here
}
```

**How many punishments a player has, without blocking the server thread**

```java
BansApi.find().ifPresent(bans -> bans.history(player.getUniqueId())
        .thenAccept(history -> discord.send(player.getName() + " has " + history.size() + " punishments")));
```
