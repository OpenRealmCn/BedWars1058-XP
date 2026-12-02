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
 * Language paths used by the arena setup editor.
 * <p>
 * Kept out of {@link com.andrei1058.bedwars.api.language.Messages} on purpose: those keys are
 * written into the shipped language files, while these only exist while a setup session is open.
 */
public final class SetupEditorPaths {

    private SetupEditorPaths() {
    }

    private static final String ROOT = "setup-editor.";

    /* Tools held by the builder */
    public static final String ITEM_MENU_NAME = ROOT + "item.menu.name";
    public static final String ITEM_MENU_LORE = ROOT + "item.menu.lore";
    public static final String ITEM_ALIGN_ANGLE_NAME = ROOT + "item.align-angle.name";
    public static final String ITEM_ALIGN_ANGLE_LORE = ROOT + "item.align-angle.lore";
    public static final String ITEM_ALIGN_LOCATION_NAME = ROOT + "item.align-location.name";
    public static final String ITEM_ALIGN_LOCATION_LORE = ROOT + "item.align-location.lore";

    /* Main menu */
    public static final String MENU_TITLE = ROOT + "menu.title";
    public static final String MENU_LOBBY = ROOT + "menu.lobby";
    public static final String MENU_SPECTATOR = ROOT + "menu.spectator";
    public static final String MENU_WAITING_POS1 = ROOT + "menu.waiting-pos1";
    public static final String MENU_WAITING_POS2 = ROOT + "menu.waiting-pos2";
    public static final String MENU_TEAMS = ROOT + "menu.teams";
    public static final String MENU_BED = ROOT + "menu.bed";
    public static final String MENU_SPAWN = ROOT + "menu.spawn";
    public static final String MENU_SHOP = ROOT + "menu.shop";
    public static final String MENU_UPGRADE = ROOT + "menu.upgrade";
    public static final String MENU_NEAREST_TEAM_HINT = ROOT + "menu.nearest-team-hint";
    public static final String MENU_GENERATORS = ROOT + "menu.generators";
    public static final String MENU_TYPE = ROOT + "menu.type";
    public static final String MENU_SAVE = ROOT + "menu.save";
    public static final String MENU_ENABLE = ROOT + "menu.enable";
    public static final String MENU_DISABLE = ROOT + "menu.disable";
    public static final String MENU_BACK = ROOT + "menu.back";

    /* Shared lore */
    public static final String LORE_CLICK = ROOT + "lore.click";
    public static final String LORE_APPLY = ROOT + "lore.apply";
    public static final String LORE_REMOVE = ROOT + "lore.remove";
    public static final String LORE_ADD = ROOT + "lore.add";
    public static final String LORE_DONE = ROOT + "lore.done";
    public static final String LORE_MISSING = ROOT + "lore.missing";
    public static final String LORE_CLOSE = ROOT + "lore.close";
    public static final String LORE_TEAM_SIZE = ROOT + "lore.team-size";

    /* Generator sub menu */
    public static final String GENERATOR_TEAM = ROOT + "generator.team";
    public static final String GENERATOR_TEAM_HINT = ROOT + "generator.team-hint";
    public static final String GENERATOR_DIAMOND = ROOT + "generator.diamond";
    public static final String GENERATOR_EMERALD = ROOT + "generator.emerald";
    public static final String GENERATOR_REMOVE = ROOT + "generator.remove";
    public static final String GENERATOR_REMOVE_HINT = ROOT + "generator.remove-hint";

    /* Mode sub menu */
    public static final String TYPE_SOLO = ROOT + "type.solo";
    public static final String TYPE_DOUBLES = ROOT + "type.doubles";
    public static final String TYPE_3V3V3V3 = ROOT + "type.3v3v3v3";
    public static final String TYPE_4V4V4V4 = ROOT + "type.4v4v4v4";
    public static final String TYPE_NOTE = ROOT + "type.note";

    /* Feedback */
    public static final String NO_SESSION = ROOT + "message.no-session";
    public static final String NOT_ENOUGH_ROOM = ROOT + "message.no-room";

    public static final String TEAM_STATUS_SET = ROOT + "team.status.set";
    public static final String TEAM_STATUS_MISSING = ROOT + "team.status.missing";
    public static final String TEAM_TOOLTIP_ADD = ROOT + "team.tooltip.add";
    public static final String TEAM_TOOLTIP_REMOVE = ROOT + "team.tooltip.remove";
}
