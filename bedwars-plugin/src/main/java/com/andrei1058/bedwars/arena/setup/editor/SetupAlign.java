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

/**
 * Rounding helpers used by the setup editor tools.
 * <p>
 * Standalone maths so it can be unit tested without a running server.
 */
public final class SetupAlign {

    /**
     * Step used when snapping a yaw angle, in degrees.
     */
    public static final double YAW_STEP = 22.5D;

    /**
     * Step used when snapping a pitch angle, in degrees.
     */
    public static final double PITCH_STEP = 22.5D;

    /**
     * Step used when snapping a horizontal coordinate, in blocks.
     */
    public static final double LOCATION_STEP = 0.5D;

    private SetupAlign() {
    }

    /**
     * Snap a yaw angle to the nearest multiple of {@link #YAW_STEP}.
     *
     * @param yaw yaw in degrees, may be outside -180..180.
     * @return snapped yaw, wrapped into -180..180.
     */
    public static float snapYaw(float yaw) {
        double wrapped = wrapDegrees(yaw);
        double snapped = Math.round(wrapped / YAW_STEP) * YAW_STEP;
        return (float) wrapDegrees(snapped);
    }

    /**
     * Snap a pitch angle to the nearest multiple of {@link #PITCH_STEP}.
     *
     * @param pitch pitch in degrees.
     * @return snapped pitch, clamped into -90..90.
     */
    public static float snapPitch(float pitch) {
        double clamped = Math.max(-90.0D, Math.min(90.0D, pitch));
        double snapped = Math.round(clamped / PITCH_STEP) * PITCH_STEP;
        return (float) Math.max(-90.0D, Math.min(90.0D, snapped));
    }

    /**
     * Snap a horizontal coordinate to the nearest multiple of {@link #LOCATION_STEP}.
     *
     * @param coordinate axis coordinate.
     * @return snapped coordinate.
     */
    public static double snapHorizontal(double coordinate) {
        return Math.round(coordinate / LOCATION_STEP) * LOCATION_STEP;
    }

    /**
     * Wrap an angle into -180..180.
     *
     * @param degrees angle in degrees.
     * @return wrapped angle.
     */
    public static double wrapDegrees(double degrees) {
        double value = degrees % 360.0D;
        if (value >= 180.0D) value -= 360.0D;
        if (value < -180.0D) value += 360.0D;
        return value;
    }
}
