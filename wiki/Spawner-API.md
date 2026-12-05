# Spawner API

TulparSpawner's stackable spawner blocks: where each one is, who placed it, and the spawners it holds. Available while
TulparSpawner's `Spawner` module is enabled. Vanilla spawners are not part of this API.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-spawner-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparSpawner]
```

## Getting the API

```java
SpawnerApi.find().ifPresent(spawners -> ...);   // optional
SpawnerApi spawners = SpawnerApi.get();         // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.spawner`, events in `com.tulparmc.api.spawner.event`.

## Methods

Every method reads TulparSpawner's memory: cheap, callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `at(Location)` | `Optional<Spawner>` | The block at the location's block; empty for a vanilla spawner or no spawner |
| `inChunk(Chunk)` | `List<Spawner>` | Every spawner block in the chunk |
| `maxPerBlock()` | `int` | How many spawners one block may hold |
| `maxTypesPerBlock()` | `int` | How many different types one block may hold |

## Values

### `Spawner`

| Component | Type | Meaning |
|---|---|---|
| `world` | `String` | The block's world |
| `x`, `y`, `z` | `int` | The block's coordinates |
| `owner` | `UUID` | The player who placed the block |
| `stack` | `Map<EntityType, Integer>` | The working spawners by type, in the order they were added |

`size()` is the total of the stack. Spawners that wait for the owner (after the block was switched to a single type)
are not in the stack.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `SpawnerPlaceEvent` | A player placed a new block; `spawner()` | server thread | no |
| `SpawnerStackEvent` | A player added spawners to a block; `spawner()` (after), `type()`, `added()`, `actorId()` | server thread | no |
| `SpawnerBreakEvent` | A player broke a block or took spawners out; `spawner()` (before), `actorId()`, `drops()`, `blockRemoved()` | server thread | no |

The events are not cancellable: the change is already saved when they fire.

## Examples

**Say how big a block is when someone looks at it**

```java
SpawnerApi.find()
        .flatMap(spawners -> spawners.at(block.getLocation()))
        .ifPresent(spawner -> player.sendMessage("This spawner holds " + spawner.size() + " spawners."));
```

**Count the spawners a player breaks**

```java
@EventHandler
public void onBreak(SpawnerBreakEvent event) {
    if (event.blockRemoved()) {
        getLogger().info(event.actorId() + " removed a block of " + event.spawner().size() + " spawners");
    }
}
```

**Announce a big stack on Discord**

```java
@EventHandler
public void onStack(SpawnerStackEvent event) {
    if (event.spawner().size() >= 1000) {
        discord.send(event.actorId() + " brought a spawner to " + event.spawner().size());   // send() must not block the server thread
    }
}
```
