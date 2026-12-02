/*
 * BedWars1058 - A bed wars mini-game.
 * Copyright (C) 2021 Andrei Dascălu
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 * Contact e-mail: andrew.dascalu@gmail.com
 */

package com.andrei1058.bedwars.arena.setup.editor;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SetupAlignTest {

    private static final float DELTA = 0.0001F;

    @Test
    public void snapYawRoundsToNearest22Point5() {
        assertEquals(0.0F, SetupAlign.snapYaw(0.0F), DELTA);
        assertEquals(0.0F, SetupAlign.snapYaw(10.0F), DELTA);
        assertEquals(22.5F, SetupAlign.snapYaw(12.0F), DELTA);
        assertEquals(45.0F, SetupAlign.snapYaw(40.0F), DELTA);
        assertEquals(-45.0F, SetupAlign.snapYaw(-40.0F), DELTA);
        assertEquals(90.0F, SetupAlign.snapYaw(89.9F), DELTA);
    }

    @Test
    public void snapYawWrapsOutOfRangeAngles() {
        assertEquals(0.0F, SetupAlign.snapYaw(360.0F), DELTA);
        assertEquals(45.0F, SetupAlign.snapYaw(405.0F), DELTA);
        assertEquals(-45.0F, SetupAlign.snapYaw(-405.0F), DELTA);
        /* 180 and -180 point the same way; the range is half open so the result is -180. */
        assertEquals(-180.0F, SetupAlign.snapYaw(180.0F), DELTA);
        assertEquals(-180.0F, SetupAlign.snapYaw(-180.0F), DELTA);
    }

    @Test
    public void snapPitchStaysInsideVanillaRange() {
        assertEquals(0.0F, SetupAlign.snapPitch(0.0F), DELTA);
        assertEquals(22.5F, SetupAlign.snapPitch(20.0F), DELTA);
        assertEquals(-22.5F, SetupAlign.snapPitch(-20.0F), DELTA);
        assertEquals(90.0F, SetupAlign.snapPitch(90.0F), DELTA);
        assertEquals(90.0F, SetupAlign.snapPitch(120.0F), DELTA);
        assertEquals(-90.0F, SetupAlign.snapPitch(-120.0F), DELTA);
    }

    @Test
    public void snapHorizontalRoundsToHalfBlocks() {
        assertEquals(0.0D, SetupAlign.snapHorizontal(0.0D), 0.0001D);
        assertEquals(0.0D, SetupAlign.snapHorizontal(0.2D), 0.0001D);
        assertEquals(0.5D, SetupAlign.snapHorizontal(0.3D), 0.0001D);
        assertEquals(1.0D, SetupAlign.snapHorizontal(0.8D), 0.0001D);
        assertEquals(-1.0D, SetupAlign.snapHorizontal(-0.8D), 0.0001D);
        assertEquals(123.5D, SetupAlign.snapHorizontal(123.4D), 0.0001D);
    }

    @Test
    public void wrapDegreesProducesHalfOpenRange() {
        assertEquals(0.0D, SetupAlign.wrapDegrees(360.0D), 0.0001D);
        /* Half open range: 180 folds onto -180, they are the same heading. */
        assertEquals(-180.0D, SetupAlign.wrapDegrees(180.0D), 0.0001D);
        assertEquals(-180.0D, SetupAlign.wrapDegrees(-180.0D), 0.0001D);
        assertEquals(10.0D, SetupAlign.wrapDegrees(370.0D), 0.0001D);
        assertEquals(-10.0D, SetupAlign.wrapDegrees(-370.0D), 0.0001D);
        assertEquals(170.0D, SetupAlign.wrapDegrees(530.0D), 0.0001D);
    }

    @Test
    public void snappedAnglesAreAlwaysMultiplesOfTheStep() {
        for (float yaw = -720.0F; yaw <= 720.0F; yaw += 7.3F) {
            float snapped = SetupAlign.snapYaw(yaw);
            double remainder = Math.abs(snapped / SetupAlign.YAW_STEP - Math.round(snapped / SetupAlign.YAW_STEP));
            assertEquals("yaw " + yaw + " produced " + snapped, 0.0D, remainder, 0.0001D);
        }
        for (float pitch = -180.0F; pitch <= 180.0F; pitch += 3.1F) {
            float snapped = SetupAlign.snapPitch(pitch);
            double remainder = Math.abs(snapped / SetupAlign.PITCH_STEP - Math.round(snapped / SetupAlign.PITCH_STEP));
            assertEquals("pitch " + pitch + " produced " + snapped, 0.0D, remainder, 0.0001D);
        }
    }
}
