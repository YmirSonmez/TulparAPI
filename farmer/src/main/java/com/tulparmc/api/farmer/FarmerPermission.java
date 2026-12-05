package com.tulparmc.api.farmer;

/** What a member of a farmer may do. The owner may do everything. */
public enum FarmerPermission {

    /** Open the farmer and see its storage and statistics. Without it the others are not given. */
    VIEW,
    /** Sell products; the money goes to the member who sells. */
    SELL,
    /** Upgrade levels and change the switches (collect, Sell all, auto-sell). */
    SETTINGS,
    /** Withdraw products into the inventory. */
    TAKE
}
