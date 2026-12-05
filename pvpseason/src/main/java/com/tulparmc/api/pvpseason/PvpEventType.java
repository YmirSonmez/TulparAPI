package com.tulparmc.api.pvpseason;

/** The automatic season events, as TulparPvpSeason names them in its events.yml. */
public enum PvpEventType {

    /** King of the hill: a lone player standing in the zone earns points every second. */
    KOTH,
    /** Supply drop: a chest at announced coordinates; the first fighter to open it gets the loot. */
    SUPPLY,
    /** Juggernaut: the fighter with the longest streak grows stronger; their killer is paid well. */
    JUGGERNAUT,
    /** Kill rush: kill and assist points are multiplied in the arena for a while. */
    KILLRUSH,
    /** Item rain: loot falls from the sky at random spots. */
    ITEMRAIN,
    /** A mutator: every fighter in the arena gets the mutator's effects for a while. */
    MUTATOR
}
