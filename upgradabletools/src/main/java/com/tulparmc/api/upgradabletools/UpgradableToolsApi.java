package com.tulparmc.api.upgradabletools;

import com.tulparmc.api.TulparApi;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Optional;

/**
 * TulparUpgradableTools: tools, weapons and armour that climb levels through quests and materials.
 *
 * <p>An item is a tool once mastery has started on it (a player holding a plain item of a group starts it, or it is
 * handed out as a tool). A plain item of a group is not a tool until then: {@link #groupOf(Material)} tells which group a
 * material belongs to.
 *
 * <p>Every method reads the item itself, where a tool keeps its data, and the loaded group files. Nothing is read from
 * the database, so every method is cheap and can be called from any thread. A level-up is announced by
 * {@link com.tulparmc.api.upgradabletools.event.ToolLevelUpEvent}.
 *
 * <pre>{@code
 * UpgradableToolsApi.find().flatMap(tools -> tools.tool(item))
 *         .ifPresent(tool -> player.sendMessage("Level " + tool.level() + " of " + tool.maxLevel()));
 * }</pre>
 *
 * Available while TulparUpgradableTools' {@code Mastery} module is enabled.
 */
public interface UpgradableToolsApi {

    /** The API, or empty when TulparUpgradableTools (or its Mastery module) is not enabled. */
    static Optional<UpgradableToolsApi> find() {
        return TulparApi.find(UpgradableToolsApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparUpgradableTools (or its Mastery module) is not enabled
     */
    static UpgradableToolsApi get() {
        return TulparApi.get(UpgradableToolsApi.class);
    }

    /** The tool {@code item} is; empty when it is not a tool, or {@code item} is null or empty. */
    Optional<UpgradableTool> tool(ItemStack item);

    /** Whether {@code item} is a tool: the same as {@code tool(item).isPresent()}. */
    boolean isTool(ItemStack item);

    /** The loaded group with this id (case-insensitive); empty when there is no such group or its file is broken. */
    Optional<ToolGroup> group(String id);

    /** Every loaded group. */
    List<ToolGroup> groups();

    /**
     * The group {@code material} belongs to, so an item of that material can become a tool of it; empty when no group
     * uses the material. It says nothing about a particular item, which may already be a tool or not.
     */
    Optional<ToolGroup> groupOf(Material material);
}
