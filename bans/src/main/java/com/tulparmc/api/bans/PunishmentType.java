package com.tulparmc.api.bans;

/** What a punishment does. */
public enum PunishmentType {

    /** Keeps the player's account off the network. */
    BAN,
    /** Keeps the player's address off the network. */
    IP_BAN,
    /** Stops the player from chatting and messaging. */
    MUTE,
    /** Stops chatting and messaging from the player's address. */
    IP_MUTE,
    /** Removes the player from the server at once. Never active afterwards. */
    KICK,
    /** A recorded warning. Never active. */
    WARN
}
