package com.tulparmc.api.uxmpvp;

/** How two players stand to each other, as the active {@link TeamProvider} sees it. */
public enum TeamRelation {

    /** Both are in the same team. */
    SAME_TEAM,

    /** Their teams are allied. */
    ALLY,

    /** Both are in a team, and the teams are different and not allied. */
    ENEMY,

    /** At least one of them is in no team (or no team provider is active). */
    NO_TEAM
}
