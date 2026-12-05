package com.tulparmc.api.farmer;

/**
 * A farmer's lifetime statistics, summed over every product.
 *
 * @param collected how many items it collected from its claim
 * @param sold      how many items it sold
 * @param earned    the money its sales paid the owner or sellers, after tax
 */
public record FarmerTotals(long collected, long sold, double earned) {
}
