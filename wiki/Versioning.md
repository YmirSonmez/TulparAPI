# Versioning

TulparAPI has one version for all modules, released as a git tag (`1.0.0`, `1.1.0` ...).

| Change | Version step |
|---|---|
| New method, event, value or record component | minor (`1.0.0` → `1.1.0`) |
| Javadoc or wiki fix | patch (`1.0.0` → `1.0.1`) |
| A method, event or value removed, or its meaning changed | major (`1.x` → `2.0.0`) |

- Only Tulpar plugins implement the API interfaces, so a new interface method is not a breaking change for you.
- Record constructors are for the Tulpar plugins: a new record component changes the constructor. Read values through
  their accessors (`clan.name()`), never construct them in your plugin.
- Something about to be removed is marked `@Deprecated(forRemoval = true)` for at least one minor version first.

The Tulpar plugins on a server always carry the API version they were built with. Compile against the same or an
older version than the server runs.
