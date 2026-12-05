# UpgradableTools API

TulparUpgradableTools' tools, weapons and armour that climb levels through quests and materials: whether an item is such
a tool, its group, its level and whether it is mastered, the groups themselves, and the level-up event. Available while
TulparUpgradableTools' `Mastery` module is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-upgradabletools-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparUpgradableTools]
```

## Getting the API

```java
UpgradableToolsApi.find().ifPresent(tools -> ...);   // optional
UpgradableToolsApi tools = UpgradableToolsApi.get(); // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.upgradabletools`, events in `com.tulparmc.api.upgradabletools.event`.

An item is a tool once mastery has started on it: a player holding a plain item of a group starts it, or it is handed out
as a tool. A plain item of a group is not a tool until then. Reading is from the item itself and the loaded group files, so
every method is cheap and callable from any thread.

## Methods

| Method | Returns | Notes |
|---|---|---|
| `tool(ItemStack)` | `Optional<UpgradableTool>` | The tool the item is; empty for a non-tool, `null` or empty |
| `isTool(ItemStack)` | `boolean` | Same as `tool(item).isPresent()` |
| `group(String id)` | `Optional<ToolGroup>` | A loaded group, case-insensitive; empty when its file is broken or missing |
| `groups()` | `List<ToolGroup>` | Every loaded group |
| `groupOf(Material)` | `Optional<ToolGroup>` | The group a material belongs to; says nothing about a particular item |

## Values

### `UpgradableTool`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | Stable id of the tool; a duplicated copy gets a new one |
| `group` | `String` | The group's id |
| `level` | `int` | The level reached: 0 for a fresh tool |
| `maxLevel` | `int` | The group's highest level; 0 when the group's file is not loaded |
| `mastered` | `boolean` | It can climb no further: it reached its highest level, or its climb ended early by chance |

### `ToolGroup`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The group's id, the name of its file without `.yml` |
| `maxLevel` | `int` | The highest level a tool of this group can reach |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `ToolLevelUpEvent` | A player upgraded a tool to a new level; `playerId()`, `tool()` (the tool with its new level) | server thread | no |

The event is not fired when staff change a tool's level with a command, only for a level the player reached.

## Examples

**Announce a mastered tool**

```java
@EventHandler
public void onLevelUp(ToolLevelUpEvent event) {
    if (event.tool().mastered()) {
        Player player = Bukkit.getPlayer(event.playerId());
        if (player != null) {
            player.sendMessage("Your " + event.tool().group() + " is mastered at level " + event.tool().level() + "!");
        }
    }
}
```

**Show the level of the item in the player's hand**

```java
String text = UpgradableToolsApi.find()
        .flatMap(tools -> tools.tool(player.getInventory().getItemInMainHand()))
        .map(tool -> "Level " + tool.level() + " / " + tool.maxLevel())
        .orElse("");
```

**Which group a material would join**

```java
boolean upgradable = UpgradableToolsApi.find()
        .flatMap(tools -> tools.groupOf(Material.DIAMOND_SWORD))
        .isPresent();
```
