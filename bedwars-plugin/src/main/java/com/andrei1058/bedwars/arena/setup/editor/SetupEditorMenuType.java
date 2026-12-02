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
 * Identifies which editor screen an inventory belongs to.
 */
public enum SetupEditorMenuType {

    /* Main menu */
    MAIN,
    /* Team management: create and remove teams */
    TEAMS,
    /* Pick a team, then set its bed */
    TEAM_BED,
    /* Pick a team, then set its spawn */
    TEAM_SPAWN,
    /* Generator picker: team generators, global generators, removal */
    GENERATORS,
    /* Game mode picker */
    TYPE
}
