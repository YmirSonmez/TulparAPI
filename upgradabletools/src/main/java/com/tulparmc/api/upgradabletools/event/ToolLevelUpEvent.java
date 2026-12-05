package com.tulparmc.api.upgradabletools.event;

import com.tulparmc.api.upgradabletools.UpgradableTool;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player upgraded a tool to a new level: they finished its quests and materials and took its rewards. The tool is
 * already written with the new level, and {@link UpgradableTool#mastered()} says whether it can climb further.
 *
 * <p>Not fired when staff change a tool's level with a command: only for a level the player reached.
 *
 * <p>Fired on the server thread.
 */
public final class ToolLevelUpEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final UpgradableTool tool;

    /**
     * @param playerId the player who upgraded the tool
     * @param tool     the tool with its new level
     */
    public ToolLevelUpEvent(UUID playerId, UpgradableTool tool) {
        super(false);
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.tool = Objects.requireNonNull(tool, "tool");
    }

    /** The player who upgraded the tool. */
    public UUID playerId() {
        return playerId;
    }

    /** The tool as it is after the upgrade: its new level and whether it is mastered. */
    public UpgradableTool tool() {
        return tool;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
