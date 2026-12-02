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
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

/**
 * Items handed to the builder while a setup session is open.
 * <p>
 * They live in fixed hotbar slots and are recognised by slot only, so no NBT marker is needed.
 * Callers must confirm the player is in a setup session before trusting a slot.
 */
public final class SetupEditorItems {

    public static final int SLOT_MENU = 0;
    public static final int SLOT_ALIGN_ANGLE = 1;
    public static final int SLOT_ALIGN_LOCATION = 2;

    private SetupEditorItems() {
    }

    /**
     * Give the editor tools to the builder.
     *
     * @param player builder.
     */
    public static void give(Player player) {
        if (player == null) return;
        boolean legacy = BedWars.getServerVersion().startsWith("v1_8") || BedWars.getServerVersion().startsWith("v1_12");

        player.getInventory().setItem(SLOT_MENU, build(player, material(legacy, "BOOK", "BOOK", "BOOK"), SLOT_MENU,
                SetupEditorPaths.ITEM_MENU_NAME, SetupEditorPaths.ITEM_MENU_LORE));

        player.getInventory().setItem(SLOT_ALIGN_ANGLE, build(player, BedWars.nms.materialPlayerHead(), SLOT_ALIGN_ANGLE,
                SetupEditorPaths.ITEM_ALIGN_ANGLE_NAME, SetupEditorPaths.ITEM_ALIGN_ANGLE_LORE));

        player.getInventory().setItem(SLOT_ALIGN_LOCATION, build(player, material(legacy, "ARMOR_STAND", "ARMOR_STAND", "ARMOR_STAND"), SLOT_ALIGN_LOCATION,
                SetupEditorPaths.ITEM_ALIGN_LOCATION_NAME, SetupEditorPaths.ITEM_ALIGN_LOCATION_LORE));

        player.updateInventory();
    }

    /**
     * Remove the editor tools from the builder, leaving anything else in the inventory alone.
     *
     * @param player builder.
     */
    public static void clear(Player player) {
        if (player == null) return;
        for (int slot : new int[]{SLOT_MENU, SLOT_ALIGN_ANGLE, SLOT_ALIGN_LOCATION}) {
            ItemStack current = player.getInventory().getItem(slot);
            if (current == null || current.getType() == Material.AIR) continue;
            if (!hasMarker(current, marker(slot))) continue;
            player.getInventory().setItem(slot, new ItemStack(Material.AIR));
        }
        player.updateInventory();
    }

    /**
     * Check whether a slot currently holds the editor tool that belongs to it.
     *
     * @param player builder.
     * @param slot   hotbar slot.
     * @return true when the slot holds the tool that belongs there.
     */
    public static boolean isEditorTool(Player player, int slot) {
        if (player == null) return false;
        if (slot != SLOT_MENU && slot != SLOT_ALIGN_ANGLE && slot != SLOT_ALIGN_LOCATION) return false;
        ItemStack current = player.getInventory().getItem(slot);
        if (current == null || current.getType() == Material.AIR) return false;
        return hasMarker(current, marker(slot));
    }

    private static boolean hasMarker(ItemStack itemStack, String marker) {
        if (itemStack == null) return false;
        if (!itemStack.hasItemMeta()) return false;
        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null || !meta.hasLore()) return false;
        List<String> lore = meta.getLore();
        if (lore == null || lore.isEmpty()) return false;
        return lore.get(lore.size() - 1).contains(marker);
    }

    private static ItemStack build(Player player, Material material, int slot, String namePath, String lorePath) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) return itemStack;
        meta.setDisplayName(SetupEditorLang.get(player, namePath));
        List<String> lore = new ArrayList<>(SetupEditorLang.getList(player, lorePath));
        lore.add(marker(slot));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
        return itemStack;
    }

    private static Material material(boolean legacy, String v18, String v12, String v13) {
        if (legacy) {
            return BedWars.getServerVersion().startsWith("v1_8") ? Material.valueOf(v18) : Material.valueOf(v12);
        }
        return Material.valueOf(v13);
    }

    /**
     * Hidden last lore line identifying who the tool belongs to.
     * <p>
     * The slot is part of the marker so a tool dragged to another slot is no longer accepted there.
     */
    private static String marker(int slot) {
        return "§8§m§o§r§0§0§9" + slot;
    }
}
