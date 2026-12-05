# Moderation API

TulparModeration's live state: which players are frozen, which staff are vanished, which staff are on duty, and whether one
player can see another. Available while TulparModeration's `Core` module is enabled; each part answers only while its own
module (`Freeze`, `Vanish`, `Staff`) is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-moderation-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparModeration]
```

## Getting the API

```java
ModerationApi.find().ifPresent(moderation -> ...);   // optional
ModerationApi moderation = ModerationApi.get();      // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.moderation`, events in `com.tulparmc.api.moderation.event`.

## Methods

Every method reads TulparModeration's memory, never the database: cheap, callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `freeze(UUID playerId)` | `Optional<Freeze>` | The player's active freeze; empty when not frozen or the freeze module is off |
| `frozenPlayers()` | `List<Freeze>` | Every player frozen right now |
| `vanish(UUID playerId)` | `Optional<Vanish>` | The player's vanish session on this server |
| `vanished()` | `List<Vanish>` | Every vanished player on this server |
| `canSee(UUID viewerId, UUID targetId)` | `boolean` | Whether the viewer sees the target as online. Everyone is visible with the vanish module off |
| `staffDuty(UUID playerId)` | `Optional<StaffDuty>` | The player's staff session on this server |
| `staffOnDuty()` | `List<StaffDuty>` | Every staff member on duty on this server |

## Values

### `Freeze`

| Component | Type | Meaning |
|---|---|---|
| `playerId` | `UUID` | The frozen player |
| `playerName` | `String` | Their name when frozen |
| `staffId` | `Optional<UUID>` | The staff member who froze them; empty when the server or the console did it |
| `staffName` | `String` | Who froze them; `"CONSOLE"` when no staff member did |
| `reason` | `String` | The reason; `""` when none |
| `category` | `String` | The freeze's category, such as `default` |
| `frozenAt` | `Instant` | When they were frozen |
| `expiresAt` | `Optional<Instant>` | When it runs out; empty for a freeze without an end |

### `Vanish`

| Component | Type | Meaning |
|---|---|---|
| `playerId` | `UUID` | The vanished player |
| `playerName` | `String` | Their name |
| `level` | `String` | The vanish level they chose |
| `since` | `Instant` | When they vanished |

### `StaffDuty`

| Component | Type | Meaning |
|---|---|---|
| `staffId` | `UUID` | The staff member |
| `staffName` | `String` | Their name |
| `startedAt` | `Instant` | When the session started |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `FreezeStartEvent` | A player was frozen and saved; `freeze()` | server thread, or async when the save completes | no |
| `FreezeEndEvent` | A freeze ended (lifted, expired, or ended by the server); `freeze()`, `endedBy()` (empty when it ran out), `endReason()` | server thread, or async during the expiry check | no |
| `VanishStartEvent` | A player started vanishing; `vanish()` | server thread | no |
| `VanishEndEvent` | A player stopped vanishing, or left while vanished; `vanish()`, `disconnected()` | server thread | no |
| `StaffDutyStartEvent` | A staff member went on duty; `duty()` | server thread | no |
| `StaffDutyEndEvent` | A staff member went off duty; `duty()` | server thread | no |

Changes made on other servers of the network are not announced by these events.

## Examples

**Remind a frozen player why they are frozen when they join**

```java
@EventHandler
public void onJoin(PlayerJoinEvent event) {
    ModerationApi.find().flatMap(moderation -> moderation.freeze(event.getPlayer().getUniqueId()))
            .ifPresent(freeze -> event.getPlayer().sendMessage("Frozen: " + freeze.reason()));
}
```

**Hide vanished staff from a Discord staff list**

```java
ModerationApi.find().ifPresent(moderation -> {
    List<String> names = moderation.staffOnDuty().stream()
            .filter(duty -> moderation.vanish(duty.staffId()).isEmpty())
            .map(StaffDuty::staffName)
            .toList();
    discord.updateStaffList(names);
});
```

**Announce a freeze to a staff channel**

```java
@EventHandler
public void onFreeze(FreezeStartEvent event) {
    Freeze freeze = event.freeze();
    discord.send(freeze.staffName() + " froze " + freeze.playerName() + ": " + freeze.reason());   // async: no Bukkit calls here
}
```
