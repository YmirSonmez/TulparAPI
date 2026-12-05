# Milestones API

TulparMilestones' server goals: chains of stages that the whole server fills together, their progress, the
contribution rankings and the stage and goal completed events. Available while TulparMilestones is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-milestones-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparMilestones]
```

## Getting the API

```java
MilestonesApi.find().ifPresent(goals -> ...);   // optional
MilestonesApi goals = MilestonesApi.get();      // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.milestones`, events in `com.tulparmc.api.milestones.event`.

## Methods

Every method reads TulparMilestones' memory: cheap, callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `goals()` | `List<Goal>` | Every goal, by id |
| `goal(String goalId)` | `Optional<Goal>` | By the goal's id (its file name under `chains/`) |
| `leaderboard(String goalId, ContributionScope scope)` | `List<Contribution>` | Best first; `STAGE` is the running stage, `TOTAL` everything since the goal started |
| `contribution(String goalId, UUID playerId, ContributionScope scope)` | `Optional<Contribution>` | The player's place; empty without a contribution in that scope |

## Values

### `Goal`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The goal's id |
| `name` | `String` | The name players read, in the server's language |
| `status` | `GoalStatus` | Where it stands |
| `stageCount` | `int` | How many stages it has |
| `currentStageId` | `String` | The running stage's id; `""` when completed |
| `currentStageName` | `String` | The running stage's name; `""` when completed |
| `progress` | `double` | The running stage's progress, 0 to 1 (1 when completed) |

### `GoalStatus`

`NOT_STARTED`, `ACTIVE`, `EXPIRED`, `AWAITING_RESET` (a stage is complete and its world reset counts down), `COMPLETED`.

### `ContributionScope`

`STAGE` (the running stage; starts over with each stage), `TOTAL` (since the goal started).

### `Contribution`

| Component | Type | Meaning |
|---|---|---|
| `rank` | `int` | The place, from 1 |
| `playerId` | `UUID` | The player |
| `playerName` | `String` | The player's name as the ranking knows it |
| `points` | `double` | The player's points in the ranking's scale; compare within one ranking only |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `StageCompletedEvent` | A stage's objectives are met and its contributions are closed; `goalId()`, `stageId()`, `contributors()`, `topContributor()` | the server's global task thread, outside the milestone lock | no |
| `GoalCompletedEvent` | A goal's last stage is done; fired after its `StageCompletedEvent`; `goalId()` | the server's global task thread, outside the milestone lock | no |

## Examples

**Show the progress of a goal in a scoreboard line**

```java
String line = MilestonesApi.find()
        .flatMap(goals -> goals.goal("spawn-bridge"))
        .map(goal -> goal.currentStageName() + " " + (int) (goal.progress() * 100) + "%")
        .orElse("");
```

**Top contributor of the running stage**

```java
List<Contribution> board = MilestonesApi.find()
        .map(goals -> goals.leaderboard("spawn-bridge", ContributionScope.STAGE))
        .orElse(List.of());
if (!board.isEmpty()) {
    Contribution first = board.get(0);
    player.sendMessage(first.playerName() + " leads with " + (int) first.points() + " points");
}
```

**Announce a finished goal on Discord**

```java
@EventHandler
public void onGoalCompleted(GoalCompletedEvent event) {
    discord.send("Goal finished: " + event.goalId());   // fired on the global task thread: a Discord call is fine here
}
```
