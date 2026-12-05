package com.tulparmc.api.cosmetic.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * A player's selection in a slot was changed: they equipped or unequipped a cosmetic, or cleared the slot (by the menu,
 * a command, or staff). The selection is saved when this is fired; {@code CosmeticApi.equipped} already shows it.
 *
 * <p>A cosmetic that was chosen but that the player may not use yet (staff set it, the access comes later) is kept and
 * fires this event with {@link #equipped()} true; it shows once the access comes.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously.
 */
public final class CosmeticEquipEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final String slotKey;
    private final String cosmeticId;
    private final boolean equipped;

    /**
     * @param cosmeticId the cosmetic that was chosen, or null when the slot was cleared
     */
    public CosmeticEquipEvent(UUID playerId, String slotKey, String cosmeticId, boolean equipped) {
        super(false);
        this.playerId = playerId;
        this.slotKey = slotKey;
        this.cosmeticId = cosmeticId;
        this.equipped = equipped;
    }

    /** The player whose selection changed. */
    public UUID playerId() {
        return playerId;
    }

    /** The key of the slot that changed. */
    public String slotKey() {
        return slotKey;
    }

    /** The cosmetic that was chosen; empty when the whole slot was cleared. */
    public Optional<String> cosmeticId() {
        return Optional.ofNullable(cosmeticId);
    }

    /** Whether the cosmetic is now equipped; false when it was taken off again or the slot was cleared. */
    public boolean equipped() {
        return equipped;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
