package com.tulparmc.api.essentials;

import com.tulparmc.api.TulparApi;

import java.util.Optional;

/**
 * TulparEssentials: the everyday features of a Tulpar server, grouped by feature.
 *
 * <p>Each group is a small interface of its own ({@link #afk()}, {@link #homes()}, {@link #warps()}, {@link #kits()},
 * {@link #economy()}, {@link #shop()}). A group never returns null: when its TulparEssentials module is turned off, its
 * methods answer as if nothing exists (false, empty, an empty list). Reads come from memory, so they are cheap and can
 * be called from any thread unless a method says otherwise. Changes are announced by the events in
 * {@link com.tulparmc.api.essentials.event}.
 *
 * <pre>{@code
 * EssentialsApi.find().ifPresent(essentials ->
 *         essentials.homes().home(player.getUniqueId(), "base")
 *                 .ifPresent(home -> player.sendMessage("Your base is at " + home.location().getBlockX())));
 * }</pre>
 *
 * Available while TulparEssentials is enabled.
 */
public interface EssentialsApi {

    /** The API, or empty when TulparEssentials is not enabled. */
    static Optional<EssentialsApi> find() {
        return TulparApi.find(EssentialsApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparEssentials is not enabled
     */
    static EssentialsApi get() {
        return TulparApi.get(EssentialsApi.class);
    }

    /** AFK state of the players (the {@code afk} module). */
    AfkApi afk();

    /** Players' homes (the {@code homes} module). */
    HomeApi homes();

    /** Server warps (the {@code warps} module). */
    WarpApi warps();

    /** Server kits (the {@code kits} module). */
    KitApi kits();

    /** Currency balances that TulparEssentials keeps (the {@code economy} module). */
    EconomyApi economy();

    /** Per-unit shop prices (the {@code shop} module). */
    ShopApi shop();
}
