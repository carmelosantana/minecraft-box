/*
 * The Box - a rare nocturnal stalker that moves only while unobserved and feeds on the
 * experience of whoever watches it.
 * Copyright (C) 2026 Carmelo Santana
 *
 * This program is free software: you can redistribute it and/or modify it under the
 * terms of the GNU Affero General Public License as published by the Free Software
 * Foundation, either version 3 of the License, or (at your option) any later version.
 * See the LICENSE file at the project root for the full license text.
 */
package org.xpfarm.box.service;

/**
 * Decides whether the creature tick loop has any work this iteration, from two cheap counts and
 * no allocation. With no tracked creatures there is nothing to drive. With creatures but no
 * players online, one settling pass runs (so feeding mouths close and phases drop to DORMANT or
 * WAITING after the last player leaves), then the loop idles until a player joins or the tracked
 * count changes.
 *
 * <p>Not thread-safe; owned by one tick loop on the main thread.
 */
public final class TickGate {

    /** Tracked count at the last settling pass with nobody online, or -1 when not settled. */
    private int settledAt = -1;

    /**
     * @param tracked the number of tracked creatures
     * @param online the number of online players
     * @return {@code true} when the loop should run its full pass this iteration
     */
    public boolean shouldRun(int tracked, int online) {
        if (tracked == 0) {
            return false;
        }
        if (online > 0) {
            settledAt = -1;
            return true;
        }
        if (settledAt == tracked) {
            return false;
        }
        settledAt = tracked;
        return true;
    }
}
