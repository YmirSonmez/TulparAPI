package com.tulparmc.api.delivery;

import java.util.List;
import java.util.Objects;

/**
 * A category of the running season: the items it takes and its points and tiers.
 *
 * @param id         the category's id, used in every method that takes one
 * @param name       the name players read, in the server's language
 * @param tierPoints the points a player needs for each tier, the first tier first
 */
public record DeliveryCategory(String id, String name, List<Double> tierPoints) {

    public DeliveryCategory {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        tierPoints = List.copyOf(tierPoints);
    }
}
