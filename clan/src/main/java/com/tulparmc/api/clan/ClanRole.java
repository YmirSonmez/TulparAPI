package com.tulparmc.api.clan;

/** A member's role in their clan, highest first. */
public enum ClanRole {

    /** Owns the clan: one per clan. */
    LEADER,
    /** Runs the clan with the leader: invites, kicks, relations, bank. */
    OFFICER,
    /** Helps with members: invites and kicks below them. */
    MODERATOR,
    /** An ordinary member. */
    MEMBER;

    /** Whether this role is above {@code other} ({@link #LEADER} is above every other role). */
    public boolean isAbove(ClanRole other) {
        return ordinal() < other.ordinal();
    }
}
