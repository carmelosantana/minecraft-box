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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TickGateTest {

    @Test void emptyRegistryNeverRuns() {
        TickGate gate = new TickGate();
        assertFalse(gate.shouldRun(0, 0));
        assertFalse(gate.shouldRun(0, 5));
    }

    @Test void creaturesWithPlayersAlwaysRun() {
        TickGate gate = new TickGate();
        for (int i = 0; i < 5; i++) {
            assertTrue(gate.shouldRun(3, 1));
        }
    }

    @Test void noPlayersRunsOneSettlingPassThenIdles() {
        TickGate gate = new TickGate();
        assertTrue(gate.shouldRun(2, 0));
        assertFalse(gate.shouldRun(2, 0));
        assertFalse(gate.shouldRun(2, 0));
    }

    @Test void playerReturnThenLeavingSettlesAgain() {
        TickGate gate = new TickGate();
        assertTrue(gate.shouldRun(2, 0));
        assertFalse(gate.shouldRun(2, 0));
        assertTrue(gate.shouldRun(2, 1));
        assertTrue(gate.shouldRun(2, 0));
        assertFalse(gate.shouldRun(2, 0));
    }

    @Test void trackedCountChangeWithNoPlayersSettlesAgain() {
        TickGate gate = new TickGate();
        assertTrue(gate.shouldRun(2, 0));
        assertFalse(gate.shouldRun(2, 0));
        assertTrue(gate.shouldRun(3, 0));
        assertFalse(gate.shouldRun(3, 0));
    }
}
