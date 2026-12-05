package com.tulparmc.api.cosmetic;

import java.util.Objects;

/**
 * A cosmetic of the catalog: one choice a player can own and equip.
 *
 * @param id          the cosmetic's id, as written in the catalog (lower case)
 * @param slotKey     the key of the slot (category) it belongs to ({@link CosmeticSlot#key()})
 * @param displayName the name as the catalog writes it; it is not translated for any one viewer
 */
public record Cosmetic(String id, String slotKey, String displayName) {

    public Cosmetic {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(slotKey, "slotKey");
        Objects.requireNonNull(displayName, "displayName");
    }
}
