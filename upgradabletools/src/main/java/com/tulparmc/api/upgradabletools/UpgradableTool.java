package com.tulparmc.api.upgradabletools;

import java.util.Objects;

/**
 * A tool as it was when you asked for it.
 *
 * @param id        the tool's id; stable for the tool's whole life (a duplicated copy gets a new one)
 * @param group     the id of the group it belongs to ({@link ToolGroup#id()})
 * @param level     the level it has reached: 0 for a fresh tool, up to {@code maxLevel}
 * @param maxLevel  the highest level of its group; 0 when the group's file is not loaded
 * @param mastered  whether it can climb no further: it reached its highest level, or its climb ended early by chance
 */
public record UpgradableTool(String id, String group, int level, int maxLevel, boolean mastered) {

    public UpgradableTool {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(group, "group");
    }
}
