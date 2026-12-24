package com.tulparmc.api.uxmpvp;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * A team as a {@link TeamProvider} describes it.
 *
 * @param id      the team's stable id in the provider's own plugin (never empty)
 * @param name    the team's display name, plain text (never null; empty when the plugin has none)
 * @param members every member's id, online or not; empty when the provider cannot list them
 */
public record TeamInfo(String id, String name, Set<UUID> members) {

    public TeamInfo {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        members = Set.copyOf(members);
    }
}
