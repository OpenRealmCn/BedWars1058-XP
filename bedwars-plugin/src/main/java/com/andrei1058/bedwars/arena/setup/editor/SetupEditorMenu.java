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

import com.andrei1058.bedwars.BedWars;
import com.andrei1058.bedwars.arena.SetupSession;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds every arena setup editor screen.
 * <p>
 * Screens never write arena data themselves: clicking an item dispatches the matching
 * {@code /bw} setup sub command, so existing validation and config persistence still apply.
 */
public final class SetupEditorMenu {

    /* Main menu slots. */
    public static final int SLOT_LOBBY = 11;
    public static final int SLOT_SPECTATOR = 12;
    public static final int SLOT_TEAMS = 13;
    public static final int SLOT_BED = 14;
    public static final int SLOT_SPAWN = 15;
    public static final int SLOT_SHOP = 20;
    public static final int SLOT_UPGRADE = 21;
    public static final int SLOT_GENERATORS = 22;
    public static final int SLOT_WAITING_POS1 = 23;
    public static final int SLOT_WAITING_POS2 = 24;
    public static final int SLOT_TYPE = 26;
    public static final int SLOT_SAVE = 39;
    public static final int SLOT_ENABLE = 40;
    public static final int SLOT_DISABLE = 41;
    public static final int SLOT_BACK = 49;

    private SetupEditorMenu() {
    }

    /**
     * Open the main editor menu.
     *
     * @param player builder.
     */
    public static void openMain(Player player) {
        SetupSession session = SetupSession.getSession(player.getUniqueId());
        if (session == null) {
            player.sendMessage(SetupEditorLang.get(player, SetupEditorPaths.NO_SESSION));
            return;
        }
        SetupEditorHolder holder = new SetupEditorHolder(SetupEditorMenuType.MAIN);
        Inventory inventory = Bukkit.createInventory(holder, 54, SetupEditorLang.get(player, SetupEditorPaths.MENU_TITLE));
        holder.setInventory(inventory);

        boolean legacy = isLegacyVersion();
        inventory.setItem(SLOT_LOBBY, item(player, mat(legacy, "ENDER_PEARL", "ENDER_PEARL", "ENDER_PEARL"),
                SetupEditorPaths.MENU_LOBBY, lore(player, hasLobby(session) ? SetupEditorPaths.LORE_DONE : SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_SPECTATOR, item(player, mat(legacy, "EYE_OF_ENDER", "EYE_OF_ENDER", "ENDER_EYE"),
                SetupEditorPaths.MENU_SPECTATOR, lore(player, hasSpectator(session) ? SetupEditorPaths.LORE_DONE : SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_TEAMS, item(player, mat(legacy, "SIGN", "SIGN", "OAK_SIGN"),
                SetupEditorPaths.MENU_TEAMS, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_BED, item(player, mat(legacy, "BED", "BED", "RED_BED"),
                SetupEditorPaths.MENU_BED, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_SPAWN, item(player, mat(legacy, "FEATHER", "FEATHER", "FEATHER"),
                SetupEditorPaths.MENU_SPAWN, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_SHOP, item(player, mat(legacy, "CHEST", "CHEST", "CHEST"),
                SetupEditorPaths.MENU_SHOP, lore(player, SetupEditorPaths.MENU_NEAREST_TEAM_HINT)));
        inventory.setItem(SLOT_UPGRADE, item(player, mat(legacy, "ANVIL", "ANVIL", "ANVIL"),
                SetupEditorPaths.MENU_UPGRADE, lore(player, SetupEditorPaths.MENU_NEAREST_TEAM_HINT)));
        inventory.setItem(SLOT_GENERATORS, item(player, mat(legacy, "BLAZE_POWDER", "BLAZE_POWDER", "BLAZE_POWDER"),
                SetupEditorPaths.MENU_GENERATORS, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_WAITING_POS1, item(player, mat(legacy, "STICK", "STICK", "STICK"),
                SetupEditorPaths.MENU_WAITING_POS1, lore(player, hasWaitingPos(session, 1) ? SetupEditorPaths.LORE_DONE : SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_WAITING_POS2, item(player, mat(legacy, "BLAZE_ROD", "BLAZE_ROD", "BLAZE_ROD"),
                SetupEditorPaths.MENU_WAITING_POS2, lore(player, hasWaitingPos(session, 2) ? SetupEditorPaths.LORE_DONE : SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_TYPE, item(player, mat(legacy, "NETHER_STAR", "NETHER_STAR", "NETHER_STAR"),
                SetupEditorPaths.MENU_TYPE, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_SAVE, item(player, mat(legacy, "WOOL", "WOOL", "LIGHT_BLUE_WOOL"),
                SetupEditorPaths.MENU_SAVE, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_ENABLE, item(player, mat(legacy, "EMERALD_BLOCK", "EMERALD_BLOCK", "EMERALD_BLOCK"),
                SetupEditorPaths.MENU_ENABLE, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_DISABLE, item(player, mat(legacy, "REDSTONE_BLOCK", "REDSTONE_BLOCK", "REDSTONE_BLOCK"),
                SetupEditorPaths.MENU_DISABLE, lore(player, SetupEditorPaths.LORE_CLICK)));
        inventory.setItem(SLOT_BACK, item(player, mat(legacy, "ARROW", "ARROW", "ARROW"),
                SetupEditorPaths.MENU_BACK, lore(player, SetupEditorPaths.LORE_CLOSE)));

        /* Swapping screens from inside a click handler upsets the client, so do it next tick. */
        Bukkit.getScheduler().runTask(BedWars.plugin, () -> {
            if (!player.isOnline()) return;
            player.closeInventory();
            player.openInventory(inventory);
        });
    }

    /* ------------------------------------------------------------------ helpers */

    static boolean isLegacyVersion() {
        String version = BedWars.getServerVersion();
        return version.startsWith("v1_8") || version.startsWith("v1_12");
    }

    /**
     * Pick a material name for the running server version.
     *
     * @param legacy  true for 1.8 and 1.12.
     * @param v18     name used on 1.8.
     * @param v12     name used on 1.12.
     * @param modern  name used on 1.13 and newer.
     */
    static Material mat(boolean legacy, String v18, String v12, String modern) {
        if (legacy) {
            return Material.valueOf(BedWars.getServerVersion().startsWith("v1_8") ? v18 : v12);
        }
        return Material.valueOf(modern);
    }

    static ItemStack item(Player player, Material material, String namePath, List<String> lore) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) return itemStack;
        meta.setDisplayName(SetupEditorLang.get(player, namePath));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
        return itemStack;
    }

    static ItemStack item(Player player, Material material, String namePath, String lorePath) {
        return item(player, material, namePath, lore(player, lorePath));
    }

    static List<String> lore(Player player, String... paths) {
        List<String> lore = new ArrayList<>();
        for (String path : paths) {
            lore.addAll(SetupEditorLang.getList(player, path));
        }
        return lore;
    }

    /* ------------------------------------------------------------------ state checks */

    private static boolean hasLobby(SetupSession session) {
        return session.getConfig().getYml().get("waiting.Loc") != null;
    }

    private static boolean hasSpectator(SetupSession session) {
        return session.getConfig().getYml().get("spectator-loc") != null;
    }

    private static boolean hasWaitingPos(SetupSession session, int index) {
        return session.getConfig().getYml().get("waiting.Pos" + index) != null;
    }
}
