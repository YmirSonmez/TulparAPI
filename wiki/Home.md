# TulparAPI

The public API of the Tulpar plugins (Paper 26.3 – 26.4, Java 25). Each Tulpar plugin offers a small, stable API module:
interfaces to read and change its state, immutable values, and Bukkit events.

- New here? Read [Getting Started](Getting-Started).
- Upgrading? See [Versioning](Versioning).

## Plugin APIs

| Plugin | Module | What you get |
|---|---|---|
| [TulparClan](Clan-API) | `tulpar-clan-api` | Clans, members and roles, alliances, clan bank, war matches; clan events |
| [TulparPlayerShop](PlayerShop-API) | `tulpar-playershop-api` | Physical player shops (owner, place, product, price, stock) and their events |
| [TulparPlayerWarps](PlayerWarps-API) | `tulpar-playerwarps-api` | Player warps (name, owner, place, fee, category, stars, visits) and warp events |
| [TulparRankup](Rankup-API) | `tulpar-rankup-api` | The rank ladder, current and next rank, rank requirements, the rankup itself and the rankup event |
| [TulparEssentials](Essentials-API) | `tulpar-essentials-api` | AFK state, homes, warps, kits, balances and shop prices, with AFK and kit events |
| [TulparPvpSeason](PvpSeason-API) | `tulpar-pvpseason-api` | The current season, player stats, the leaderboard, past champions and season events |
| [TulparEnvoys](Envoy-API) | `tulpar-envoys-api` | The running envoy event, its crates, starting an event, and the start, end and open events |
| [TulparSky](Sky-API) | `tulpar-sky-api` | The timed island fly, the server-wide fly window, the island ad slots and their events |
| [TulparVerse](Verse-API) | `tulpar-verse-api` | The extra worlds the server manages - their state, spawn and settings, and regenerating them |
| [TulparFishing](Fishing-API) | `tulpar-fishing-api` | Fish types and rarities, rod levels, the running tournament and its standings, and the fish caught event |
| [TulparMilestones](Milestones-API) | `tulpar-milestones-api` | Server goals (chains of stages the whole server fills together), their progress, the contribution leaderboards and the stage and goal completed events |
| [TulparDelivery](Delivery-API) | `tulpar-delivery-api` | The running delivery season and its categories, player points and tiers, the leaderboards and the items delivered event |
| [TulparDuels](Duels-API) | `tulpar-duels-api` | The matches players fight in, their statistics and ELO ratings, and match start and end events |
| [TulparKoth](Koth-API) | `tulpar-koth-api` | The running koth (its leader, its progress and its players), the schedule, the win board and koth start, capture and end events |
| [TulparUpgradableTools](UpgradableTools-API) | `tulpar-upgradabletools-api` | Tools and weapons that climb levels, their groups and level-up events |
| [TulparGames](Games-API) | `tulpar-games-api` | Available games, the game a player is in, the active round, and game start, end and win events |
| [TulparBans](Bans-API) | `tulpar-bans-api` | Punishments (bans, mutes, kicks, warnings), their history and punishment events |
| [TulparModeration](Moderation-API) | `tulpar-moderation-api` | Frozen players, vanished staff, staff on duty and their events |
| [TulparCosmetic](Cosmetic-API) | `tulpar-cosmetic-api` | Cosmetic slots, the cosmetics a player owns and has equipped, and cosmetic events |
| [TulparSpawner](Spawner-API) | `tulpar-spawner-api` | Spawner blocks (position, owner, stacked types and size) and spawner events |
| [TulparFarmer](Farmer-API) | `tulpar-farmer-api` | Claim farmers (owner, claim, members), their stored products and levels, and farmer events |
| [uxmPVPCore](UxmPvp-API) | `tulpar-uxmpvp-api` | Plug in your own team plugin (team providers), PvP statistics, combat tag state and combat start, end and kill events |

## Common base

`tulpar-api` (every module depends on it):

| Type | Use |
|---|---|
| `TulparApi.find(Type.class)` | The API or empty |
| `TulparApi.get(Type.class)` | The API or `ApiUnavailableException` |
| `TulparApi.isAvailable(Type.class)` | Whether it is there right now |
| `ApiUnavailableException` | Thrown by `get()`; `apiType()` names what was missing |
