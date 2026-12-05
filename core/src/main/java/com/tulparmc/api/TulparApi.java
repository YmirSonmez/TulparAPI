package com.tulparmc.api;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.util.Optional;

/**
 * Finds the API a Tulpar plugin offers. Each plugin registers its API in Bukkit's
 * {@link org.bukkit.plugin.ServicesManager} while it (or the module behind it) is enabled and removes it when it
 * disables or reloads, so <strong>look the API up when you use it and do not keep it in a field</strong>: a kept copy
 * stops working after {@code /<plugin> reload}.
 *
 * <p>Every plugin API has the same two shortcuts, which call this class:
 * <pre>{@code
 * ClanApi.find().ifPresent(clans -> ...);   // optional: does nothing when TulparClan is missing
 * ClanApi clans = ClanApi.get();            // required: throws ApiUnavailableException when it is missing
 * }</pre>
 */
public final class TulparApi {

    private TulparApi() {
    }

    /**
     * The API of type {@code type}, or empty when its plugin is not installed, not enabled yet or has the module
     * behind it turned off.
     */
    public static <T> Optional<T> find(Class<T> type) {
        RegisteredServiceProvider<T> registration = Bukkit.getServicesManager().getRegistration(type);
        return registration == null ? Optional.empty() : Optional.of(registration.getProvider());
    }

    /**
     * The API of type {@code type}.
     *
     * @throws ApiUnavailableException when its plugin is not installed, not enabled yet or has the module behind it
     *                                 turned off; use {@link #find(Class)} where that is a normal case
     */
    public static <T> T get(Class<T> type) {
        return find(type).orElseThrow(() -> new ApiUnavailableException(type));
    }

    /** Whether the API of type {@code type} is available right now. */
    public static boolean isAvailable(Class<?> type) {
        return Bukkit.getServicesManager().isProvidedFor(type);
    }
}
