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

import com.andrei1058.bedwars.api.language.Language;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Language lookup for the arena setup editor.
 * <p>
 * Editor keys ship with {@code SimplifiedChinese}, but a server running an older language file
 * would make {@link Language#m(String)} print a missing-key warning and show "MISSING_LANG".
 * The built-in fallbacks below keep the editor readable in that case.
 */
public final class SetupEditorLang {

    private static final Map<String, String> FALLBACKS = new HashMap<>();

    static {
        FALLBACKS.put(SetupEditorPaths.ITEM_MENU_NAME, "&e编辑菜单");
        FALLBACKS.put(SetupEditorPaths.ITEM_ALIGN_ANGLE_NAME, "&e对齐视角");
        FALLBACKS.put(SetupEditorPaths.ITEM_ALIGN_LOCATION_NAME, "&e对齐位置");

        FALLBACKS.put(SetupEditorPaths.MENU_TITLE, "&8编辑地图");
        FALLBACKS.put(SetupEditorPaths.MENU_LOBBY, "&f设置等待大厅");
        FALLBACKS.put(SetupEditorPaths.MENU_SPECTATOR, "&f设置旁观者出生点");
        FALLBACKS.put(SetupEditorPaths.MENU_WAITING_POS1, "&f设置大厅区域 A");
        FALLBACKS.put(SetupEditorPaths.MENU_WAITING_POS2, "&f设置大厅区域 B");
        FALLBACKS.put(SetupEditorPaths.MENU_TEAMS, "&f编辑队伍");
        FALLBACKS.put(SetupEditorPaths.MENU_BED, "&f设置队伍床");
        FALLBACKS.put(SetupEditorPaths.MENU_SPAWN, "&f设置队伍出生点");
        FALLBACKS.put(SetupEditorPaths.MENU_SHOP, "&f设置队伍商店");
        FALLBACKS.put(SetupEditorPaths.MENU_UPGRADE, "&f设置队伍升级点");
        FALLBACKS.put(SetupEditorPaths.MENU_NEAREST_TEAM_HINT, "&7自动识别你身边的队伍");
        FALLBACKS.put(SetupEditorPaths.MENU_GENERATORS, "&f设置资源生成点");
        FALLBACKS.put(SetupEditorPaths.MENU_TYPE, "&f设置游戏模式");
        FALLBACKS.put(SetupEditorPaths.MENU_SAVE, "&b保存地图");
        FALLBACKS.put(SetupEditorPaths.MENU_ENABLE, "&a启用地图");
        FALLBACKS.put(SetupEditorPaths.MENU_DISABLE, "&c停用地图");
        FALLBACKS.put(SetupEditorPaths.MENU_BACK, "&f返回");

        FALLBACKS.put(SetupEditorPaths.LORE_CLICK, "&e点击设置！");
        FALLBACKS.put(SetupEditorPaths.LORE_APPLY, "&e点击应用！");
        FALLBACKS.put(SetupEditorPaths.LORE_REMOVE, "&c点击移除！");
        FALLBACKS.put(SetupEditorPaths.LORE_ADD, "&a点击添加！");
        FALLBACKS.put(SetupEditorPaths.LORE_DONE, "&a已设置！");
        FALLBACKS.put(SetupEditorPaths.LORE_MISSING, "&c未设置");
        FALLBACKS.put(SetupEditorPaths.LORE_CLOSE, "&7关闭菜单");
        FALLBACKS.put(SetupEditorPaths.LORE_TEAM_SIZE, "&e每队最多 &c{players} &e人");

        FALLBACKS.put(SetupEditorPaths.GENERATOR_TEAM, "&f队伍资源点");
        FALLBACKS.put(SetupEditorPaths.GENERATOR_TEAM_HINT, "&7自动识别你身边的队伍，就近放置");
        FALLBACKS.put(SetupEditorPaths.GENERATOR_DIAMOND, "&b钻石生成点");
        FALLBACKS.put(SetupEditorPaths.GENERATOR_EMERALD, "&2绿宝石生成点");
        FALLBACKS.put(SetupEditorPaths.GENERATOR_REMOVE, "&c移除资源点");
        FALLBACKS.put(SetupEditorPaths.GENERATOR_REMOVE_HINT, "&7站到生成点 2 格内再点击");

        FALLBACKS.put(SetupEditorPaths.TYPE_SOLO, "&fSolo");
        FALLBACKS.put(SetupEditorPaths.TYPE_DOUBLES, "&fDoubles");
        FALLBACKS.put(SetupEditorPaths.TYPE_3V3V3V3, "&f3v3v3v3");
        FALLBACKS.put(SetupEditorPaths.TYPE_4V4V4V4, "&f4v4v4v4");
        FALLBACKS.put(SetupEditorPaths.TYPE_NOTE, "&7同时设置每队人数与地图分组");

        FALLBACKS.put(SetupEditorPaths.NO_SESSION, "&c你不在编辑模式中！");
        FALLBACKS.put(SetupEditorPaths.NOT_ENOUGH_ROOM, "&c物品栏空间不足！");

        FALLBACKS.put(SetupEditorPaths.TEAM_STATUS_SET, "&a已设置");
        FALLBACKS.put(SetupEditorPaths.TEAM_STATUS_MISSING, "&c未设置");
        FALLBACKS.put(SetupEditorPaths.TEAM_TOOLTIP_ADD, "&a点击创建该队伍");
        FALLBACKS.put(SetupEditorPaths.TEAM_TOOLTIP_REMOVE, "&c点击删除该队伍");
    }

    private static final Map<String, List<String>> LORE_FALLBACKS = new HashMap<>();

    static {
        LORE_FALLBACKS.put(SetupEditorPaths.ITEM_MENU_LORE, Collections.singletonList("&7右键打开编辑菜单"));
        LORE_FALLBACKS.put(SetupEditorPaths.ITEM_ALIGN_ANGLE_LORE, Collections.singletonList("&7右键把视角吸附到 22.5°"));
        LORE_FALLBACKS.put(SetupEditorPaths.ITEM_ALIGN_LOCATION_LORE, Collections.singletonList("&7右键把坐标吸附到 0.5 格"));
    }

    private SetupEditorLang() {
    }

    /**
     * Get a color translated editor message.
     *
     * @param player receiver, its language is used.
     * @param path   language path.
     */
    public static String get(Player player, String path) {
        Language language = player == null ? null : Language.getPlayerLanguage(player);
        if (language != null && isText(language, path)) {
            return Language.getMsg(player, path);
        }
        String fallback = FALLBACKS.get(path);
        if (fallback == null) {
            return path;
        }
        return ChatColor.translateAlternateColorCodes('&', fallback);
    }

    /**
     * Get a color translated editor message list.
     *
     * @param player receiver, its language is used.
     * @param path   language path.
     */
    public static List<String> getList(Player player, String path) {
        Language language = player == null ? null : Language.getPlayerLanguage(player);
        if (language != null && isText(language, path)) {
            return Language.getList(player, path);
        }
        List<String> fallback = LORE_FALLBACKS.get(path);
        if (fallback != null) {
            return fallback;
        }
        String single = FALLBACKS.get(path);
        if (single != null) {
            return Collections.singletonList(ChatColor.translateAlternateColorCodes('&', single));
        }
        return Collections.singletonList(path);
    }

    /**
     * Check that a language path holds a string or a string list.
     * <p>
     * {@code set(path, "text")} and {@code set(path + ".child", ...)} on the same file turns
     * {@code path} into a configuration section, and {@link Language#exists(String)} reports that
     * as present. Reading it as text would put the section's debug string on the menu item, so
     * anything that is not a scalar string falls back instead.
     *
     * @param language language to read.
     * @param path     language path.
     * @return true when the path can be read as text.
     */
    private static boolean isText(Language language, String path) {
        if (!language.exists(path)) return false;
        Object raw = language.getYml().get(path);
        return raw instanceof String || raw instanceof List;
    }
}
