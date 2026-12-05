package com.tulparmc.api.bans;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * TulparBans: the network's punishments (bans, IP bans, mutes, IP mutes, kicks and warnings), what is active against a
 * player right now, and their history.
 *
 * <p>The methods that answer "what is active" read TulparBans' memory, which is kept in step with the rest of the
 * network, so they are cheap and can be called from any thread. {@link #history(UUID)} reads the database and
 * completes off the server thread. Changes made on this server are announced by the events in
 * {@link com.tulparmc.api.bans.event}.
 *
 * <pre>{@code
 * BansApi.find().flatMap(bans -> bans.activeMute(player.getUniqueId()))
 *         .ifPresent(mute -> player.sendMessage("Muted: " + mute.reason()));
 * }</pre>
 *
 * Available while TulparBans' {@code punishment} module is enabled.
 */
public interface BansApi {

    /** The API, or empty when TulparBans (or its punishment module) is not enabled. */
    static Optional<BansApi> find() {
        return TulparApi.find(BansApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparBans (or its punishment module) is not enabled
     */
    static BansApi get() {
        return TulparApi.get(BansApi.class);
    }

    /**
     * The active ban on this player's account: a {@link PunishmentType#BAN} or a {@link PunishmentType#IP_BAN} recorded
     * against them. Empty when the account is not banned. The join gate also blocks an IP ban by address, so a player
     * can be refused by a ban that is not recorded against their account.
     */
    Optional<Punishment> activeBan(UUID playerId);

    /**
     * The active mute on this player's account: a {@link PunishmentType#MUTE} or a {@link PunishmentType#IP_MUTE}
     * recorded against them. Empty when the account is not muted. The chat gate also checks the player's address for an
     * IP mute.
     */
    Optional<Punishment> activeMute(UUID playerId);

    /**
     * Every punishment that is active against this player's account, of any type, IP variants included. Empty when
     * there is none. Kicks and warnings never appear here: they are never active.
     */
    List<Punishment> activePunishments(UUID playerId);

    /**
     * Every punishment recorded against this player, of every status, newest first. Reads the database, so the future
     * completes off the server thread: do not call {@code join()} on it from the server thread.
     */
    CompletableFuture<List<Punishment>> history(UUID playerId);
}
