package com.tulparmc.api.playershop;

/** What a physical shop does with its stock. */
public enum ShopMode {

    /** The shop sells its stock to visitors, who pay the shop's price. */
    SELL,
    /** The shop buys items from visitors, paid out of the budget its owner set aside. */
    BUY
}
