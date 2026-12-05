package com.tulparmc.api.upgradabletools;

import java.util.Objects;

/**
 * A group of tools: the materials that share one set of quests, rewards and levels (one group file).
 *
 * @param id       the group's id, the name of its file without {@code .yml}
 * @param maxLevel the highest level a tool of this group can reach
 */
public record ToolGroup(String id, int maxLevel) {

    public ToolGroup {
        Objects.requireNonNull(id, "id");
    }
}
