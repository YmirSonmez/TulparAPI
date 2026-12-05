package com.tulparmc.api.cosmetic;

import java.util.Objects;

/**
 * A slot: a category of cosmetics, such as trails or hats. A player equips at most {@link #maxSelections()} cosmetics
 * of a slot at a time.
 *
 * @param key           the slot's key, as written in the config (lower case)
 * @param displayName   the name as the config writes it; it is not translated for any one viewer
 * @param multiSelect   whether a player may equip several cosmetics of this slot at once
 * @param maxSelections how many cosmetics of this slot may be equipped at once; 1 for a single-choice slot
 */
public record CosmeticSlot(String key, String displayName, boolean multiSelect, int maxSelections) {

    public CosmeticSlot {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(displayName, "displayName");
    }
}
