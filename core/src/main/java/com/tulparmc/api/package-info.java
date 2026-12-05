/**
 * TulparAPI base: {@link com.tulparmc.api.TulparApi} finds a plugin's API. Each Tulpar plugin's API lives in
 * {@code com.tulparmc.api.<plugin>}, its events in {@code com.tulparmc.api.<plugin>.event}.
 *
 * <h2>Rules every Tulpar API follows</h2>
 * <ul>
 *   <li><b>Look it up each time.</b> {@code XxxApi.find()} / {@code XxxApi.get()}; never keep the instance.</li>
 *   <li><b>Values are snapshots.</b> Records and lists an API returns are immutable copies of the state when you asked;
 *       ask again for fresh data.</li>
 *   <li><b>Threads.</b> A method returning a {@link java.util.concurrent.CompletableFuture} does its work off the
 *       server thread; its result arrives on another thread, so go back to the server thread (the Bukkit or Paper
 *       scheduler) before touching the world or a player. Other methods are cheap reads from memory and can be called
 *       from any thread unless their javadoc says otherwise.</li>
 *   <li><b>Events</b> are Bukkit events: listen with {@code @EventHandler}. {@link org.bukkit.event.Event#isAsynchronous()}
 *       tells whether one was fired off the server thread; every event's javadoc says which thread fires it.</li>
 *   <li><b>No null.</b> Lookups return {@link java.util.Optional}; collections are empty, never null.</li>
 * </ul>
 */
package com.tulparmc.api;
