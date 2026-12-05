package com.tulparmc.api.delivery;

import java.util.Objects;

/**
 * What one delivery gave one category.
 *
 * @param categoryId the category's id
 * @param items      how many items of it were delivered
 * @param points     the points they gave
 */
public record CategoryDelivery(String categoryId, int items, double points) {

    public CategoryDelivery {
        Objects.requireNonNull(categoryId, "categoryId");
    }
}
