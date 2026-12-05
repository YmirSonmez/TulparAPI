package com.tulparmc.api.essentials;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

/**
 * Currency balances that TulparEssentials keeps: the primary currency Vault reads, and every other currency configured
 * in the {@code economy} module. Available while that module is enabled.
 *
 * <p>Balances of players who are online, or were loaded since they joined, are read from memory. For anyone else the
 * answer is empty: this API never waits for the database.
 */
public interface EconomyApi {

    /**
     * A player's balance in a currency.
     *
     * @param playerId   the player's id
     * @param currencyId the currency's id as configured ({@code vault} for the primary one, {@code tulpar:gems} ...)
     * @return the balance in the currency's main unit (for example {@code 12.50}); empty when the currency does not
     *         exist, the module is off, or the player's balance is not in memory
     */
    Optional<BigDecimal> balance(UUID playerId, String currencyId);
}
