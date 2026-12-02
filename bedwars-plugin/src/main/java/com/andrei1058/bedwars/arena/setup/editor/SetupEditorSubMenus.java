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
import com.andrei1058.bedwars.api.arena.team.TeamColor;
import com.andrei1058.bedwars.api.server.SetupType;
import com.andrei1058.bedwars.arena.SetupSession;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Sub screens of the arena setup editor.
 * <p>
 * Every screen lists one item per choice; the click is turned into the matching
 * {@code /bw} setup sub command by {@link SetupEditorListener}.
 */
public final class SetupEditorSubMenus {

    /* Slots used to list choices inside sub screens. */
    private static final int[] CHOICE_SLOTS = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23};

    /* Generator picker slots. */
    private static final int SLOT_GENERATOR_TEAM = 19;
    private static final int SLOT_GENERATOR_DIAMOND = 22;
    private static final int SLOT_GENERATOR_EMERALD = 25;
    private static final int SLOT_GENERATOR_REMOVE = 31;

    /* Mode picker slots. */
    private static final int[] TYPE_SLOTS = {11, 13, 15, 21};
    private static final String[] TYPE_NAMES = {"Solo", "Doubles", "3v3v3v3", "4v4v4v4"};

    private SetupEditorSubMenus() {
    }

    /* ------------------------------------------------------------------ teams */

    /**
     * Open the team management screen: existing teams can be removed, unused colours added.
     */
    public static void openTeams(Player player, SetupSession session) {
        SetupEditorHolder holder = new SetupEditorHolder(SetupEditorMenuType.TEAMS);
        Inventory inventory = Bukkit.createInventory(holder, 54, title(player, SetupEditorPaths.MENU_TEAMS));
        holder.setInventory(inventory);

        Map<String, ItemStack> entries = new LinkedHashMap<>();
        for (String team : session.getTeams()) {
            entries.put(team, teamItem(player, session, team, SetupEditorPaths.TEAM_TOOLTIP_REMOVE));
        }
        for (TeamColor color : TeamColor.values()) {
            if (hasTeam(session, color.name())) continue;
            ItemStack itemStack = wool(color);
            ItemMeta meta = itemStack.getItemMeta();
            if (meta == null) continue;
            meta.setDisplayName(color.chat() + color.name());
            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add(SetupEditorLang.get(player, SetupEditorPaths.TEAM_TOOLTIP_ADD));
            meta.setLore(lore);
            itemStack.setItemMeta(meta);
            entries.put(color.name(), itemStack);
        }

        fill(inventory, entries);
        addBack(player, inventory);
        show(player, inventory);
    }

    /**
     * Check whether a colour is already in use by a team, ignoring case.
     *
     * @param session arena setup session.
     * @param name    candidate colour name.
     * @return true when a team already uses this colour name.
     */
    private static boolean hasTeam(SetupSession session, String name) {
        for (String team : session.getTeams()) {
            if (team.equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    /**
     * Handle a click inside the team management screen.
     */
    public static void handleTeamsClick(Player player, SetupSession session, int slot) {
        if (slot == SetupEditorMenu.SLOT_BACK) {
            SetupEditorMenu.openMain(player);
            return;
        }
        ItemStack clicked = click(player, slot, CHOICE_SLOTS);
        if (clicked == null || clicked.getItemMeta() == null || clicked.getItemMeta().getDisplayName() == null) return;
        String team = org.bukkit.ChatColor.stripColor(clicked.getItemMeta().getDisplayName());
        if (team == null || team.isEmpty()) return;
        boolean existing = session.getTeams().contains(team);
        String command = existing ? "removeTeam " + team : "createTeam " + team + " " + team.toUpperCase();
        /* Reopen one tick later so the screen is rebuilt from the config the command just wrote. */
        dispatchThen(player, command, () -> openTeams(player, session));
    }

    /* ------------------------------------------------------------------ team pickers */

    /**
     * Open a screen that lists teams so the next click can apply an action to one of them.
     */
    public static void openTeamPick(Player player, SetupSession session, SetupEditorMenuType type) {
        SetupEditorHolder holder = new SetupEditorHolder(type);
        Inventory inventory = Bukkit.createInventory(holder, 54, title(player, titlePath(type)));
        holder.setInventory(inventory);

        Map<String, ItemStack> entries = new LinkedHashMap<>();
        for (String team : session.getTeams()) {
            entries.put(team, teamItem(player, session, team, SetupEditorPaths.LORE_CLICK));
        }
        fill(inventory, entries);
        addBack(player, inventory);
        show(player, inventory);
    }

    /**
     * Handle a click inside a team picker: the clicked team is handed to {@code subCommand}.
     */
    public static void handleTeamPickClick(Player player, SetupSession session, SetupEditorHolder holder, int slot, String subCommand) {
        if (slot == SetupEditorMenu.SLOT_BACK) {
            SetupEditorMenu.openMain(player);
            return;
        }
        ItemStack clicked = click(player, slot, CHOICE_SLOTS);
        if (clicked == null || clicked.getItemMeta() == null || clicked.getItemMeta().getDisplayName() == null) return;
        String team = org.bukkit.ChatColor.stripColor(clicked.getItemMeta().getDisplayName());
        if (team == null || team.isEmpty()) return;
        if (!session.getTeams().contains(team)) return;
        SetupEditorMenuType type = holder.getType();
        /* Reopen one tick later so the screen is rebuilt from the config the command just wrote. */
        dispatchThen(player, subCommand + " " + team, () -> openTeamPick(player, session, type));
    }

    /* ------------------------------------------------------------------ generators */

    /**
     * Place the team generator the builder is standing at, letting the setup sub command pick the team.
     * <p>
     * ASSISTED mode records iron, gold and emerald from a single no-argument call. ADVANCED mode
     * wants a resource kind, so each one is dispatched in turn rather than asking the builder to
     * choose; both modes end up with the same three generators on the nearest team.
     *
     * @param player  builder.
     * @param session arena setup session.
     */
    private static void placeTeamGenerator(Player player, SetupSession session) {
        if (session.getSetupType() == SetupType.ADVANCED) {
            dispatchThen(player, "addGenerator iron", () ->
                    dispatchThen(player, "addGenerator gold", () ->
                            dispatchThen(player, "addGenerator emerald", () -> openGenerators(player, session))));
        } else {
            dispatchThen(player, "addGenerator", () -> openGenerators(player, session));
        }
    }

    /**
     * Open the generator picker.
     * <p>
     * Team generators, shops and upgrades are all placed relative to the builder, so the setup
     * sub commands detect the nearest team themselves and no team has to be picked here.
     */
    public static void openGenerators(Player player, SetupSession session) {
        SetupEditorHolder holder = new SetupEditorHolder(SetupEditorMenuType.GENERATORS);
        Inventory inventory = Bukkit.createInventory(holder, 54, title(player, SetupEditorPaths.MENU_GENERATORS));
        holder.setInventory(inventory);

        boolean legacy = SetupEditorMenu.isLegacyVersion();
        ItemStack team = SetupEditorMenu.item(player,
                SetupEditorMenu.mat(legacy, "BLAZE_POWDER", "BLAZE_POWDER", "BLAZE_POWDER"),
                SetupEditorPaths.GENERATOR_TEAM, SetupEditorPaths.LORE_CLICK);
        ItemMeta teamMeta = team.getItemMeta();
        if (teamMeta != null) {
            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add(SetupEditorLang.get(player, SetupEditorPaths.GENERATOR_TEAM_HINT));
            lore.add(SetupEditorLang.get(player, SetupEditorPaths.LORE_CLICK));
            teamMeta.setLore(lore);
            team.setItemMeta(teamMeta);
        }
        inventory.setItem(SLOT_GENERATOR_TEAM, team);

        inventory.setItem(SLOT_GENERATOR_DIAMOND, SetupEditorMenu.item(player,
                SetupEditorMenu.mat(legacy, "DIAMOND", "DIAMOND", "DIAMOND"),
                SetupEditorPaths.GENERATOR_DIAMOND, SetupEditorPaths.LORE_CLICK));
        inventory.setItem(SLOT_GENERATOR_EMERALD, SetupEditorMenu.item(player,
                SetupEditorMenu.mat(legacy, "EMERALD", "EMERALD", "EMERALD"),
                SetupEditorPaths.GENERATOR_EMERALD, SetupEditorPaths.LORE_CLICK));

        ItemStack remove = SetupEditorMenu.item(player,
                SetupEditorMenu.mat(legacy, "BARRIER", "BARRIER", "BARRIER"),
                SetupEditorPaths.GENERATOR_REMOVE, SetupEditorPaths.LORE_CLICK);
        ItemMeta removeMeta = remove.getItemMeta();
        if (removeMeta != null) {
            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add(SetupEditorLang.get(player, SetupEditorPaths.GENERATOR_REMOVE_HINT));
            removeMeta.setLore(lore);
            remove.setItemMeta(removeMeta);
        }
        inventory.setItem(SLOT_GENERATOR_REMOVE, remove);

        addBack(player, inventory);
        show(player, inventory);
    }

    /**
     * Handle a click inside the generator picker.
     */
    public static void handleGeneratorsClick(Player player, SetupSession session, int slot) {
        if (slot == SetupEditorMenu.SLOT_BACK) {
            SetupEditorMenu.openMain(player);
            return;
        }
        switch (slot) {
            case SLOT_GENERATOR_TEAM:
                placeTeamGenerator(player, session);
                break;
            case SLOT_GENERATOR_DIAMOND:
                dispatchThen(player, "addGenerator diamond", () -> openGenerators(player, session));
                break;
            case SLOT_GENERATOR_EMERALD:
                dispatchThen(player, "addGenerator emerald", () -> openGenerators(player, session));
                break;
            case SLOT_GENERATOR_REMOVE:
                close(player);
                dispatch(player, "removeGenerator");
                break;
            default:
                break;
        }
    }

    /* ------------------------------------------------------------------ mode */

    /**
     * Open the game mode picker.
     */
    public static void openType(Player player, SetupSession session) {
        SetupEditorHolder holder = new SetupEditorHolder(SetupEditorMenuType.TYPE);
        Inventory inventory = Bukkit.createInventory(holder, 54, title(player, SetupEditorPaths.MENU_TYPE));
        holder.setInventory(inventory);

        boolean legacy = SetupEditorMenu.isLegacyVersion();
        Material material = SetupEditorMenu.mat(legacy, "NETHER_STAR", "NETHER_STAR", "NETHER_STAR");
        String[] names = {SetupEditorPaths.TYPE_SOLO, SetupEditorPaths.TYPE_DOUBLES,
                SetupEditorPaths.TYPE_3V3V3V3, SetupEditorPaths.TYPE_4V4V4V4};
        for (int i = 0; i < TYPE_SLOTS.length; i++) {
            if (TYPE_SLOTS[i] >= inventory.getSize()) continue;
            ItemStack itemStack = SetupEditorMenu.item(player, material, names[i], SetupEditorPaths.LORE_APPLY);
            ItemMeta meta = itemStack.getItemMeta();
            if (meta != null) {
                List<String> lore = new ArrayList<>();
                lore.add("");
                lore.add(SetupEditorLang.get(player, SetupEditorPaths.TYPE_NOTE));
                lore.add(SetupEditorLang.get(player, SetupEditorPaths.LORE_APPLY));
                meta.setLore(lore);
                itemStack.setItemMeta(meta);
            }
            inventory.setItem(TYPE_SLOTS[i], itemStack);
        }
        addBack(player, inventory);
        show(player, inventory);
    }

    /**
     * Handle a click inside the mode picker. The mode also drives {@code maxInTeam} and the arena group.
     */
    public static void handleTypeClick(Player player, int slot) {
        if (slot == SetupEditorMenu.SLOT_BACK) {
            SetupEditorMenu.openMain(player);
            return;
        }
        for (int i = 0; i < TYPE_SLOTS.length; i++) {
            if (TYPE_SLOTS[i] != slot) continue;
            close(player);
            dispatch(player, "setType " + TYPE_NAMES[i]);
            return;
        }
    }

    /* ------------------------------------------------------------------ helpers */

    private static String title(Player player, String path) {
        return SetupEditorLang.get(player, path);
    }

    private static String titlePath(SetupEditorMenuType type) {
        switch (type) {
            case TEAM_BED:
                return SetupEditorPaths.MENU_BED;
            case TEAM_SPAWN:
                return SetupEditorPaths.MENU_SPAWN;
            default:
                return SetupEditorPaths.MENU_TITLE;
        }
    }

    private static ItemStack teamItem(Player player, SetupSession session, String team, String tooltipPath) {
        ItemStack itemStack = wool(colorOf(session, team));
        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) return itemStack;
        meta.setDisplayName(session.getTeamColor(team) + team);
        List<String> lore = new ArrayList<>();
        lore.add("");
        lore.add(status(player, session, team));
        lore.add("");
        lore.add(SetupEditorLang.get(player, tooltipPath));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
        return itemStack;
    }

    /**
     * Resolve the {@link TeamColor} of a configured team, falling back to white.
     */
    private static TeamColor colorOf(SetupSession session, String team) {
        Object raw = session.getConfig().getYml().get("Team." + team + ".Color");
        if (raw == null) return TeamColor.WHITE;
        try {
            return TeamColor.valueOf(raw.toString().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return TeamColor.WHITE;
        }
    }

    private static String status(Player player, SetupSession session, String team) {
        return SetupEditorLang.get(player, hasSpawn(session, team) ? SetupEditorPaths.TEAM_STATUS_SET : SetupEditorPaths.TEAM_STATUS_MISSING);
    }

    private static boolean hasSpawn(SetupSession session, String team) {
        return session.getConfig().getYml().get("Team." + team + ".Spawn") != null;
    }

    private static ItemStack wool(TeamColor color) {
        boolean legacy = SetupEditorMenu.isLegacyVersion();
        if (legacy) {
            return new ItemStack(Material.valueOf("WOOL"), 1, color.itemByte());
        }
        return new ItemStack(TeamColor.getWool(color));
    }

    private static void fill(Inventory inventory, Map<String, ItemStack> entries) {
        int index = 0;
        for (ItemStack itemStack : entries.values()) {
            if (index >= CHOICE_SLOTS.length) break;
            inventory.setItem(CHOICE_SLOTS[index], itemStack);
            index++;
        }
    }

    private static ItemStack click(Player player, int slot, int[] allowed) {
        for (int allowedSlot : allowed) {
            if (allowedSlot != slot) continue;
            Inventory top = player.getOpenInventory().getTopInventory();
            if (top == null) return null;
            return top.getItem(slot);
        }
        return null;
    }

    private static void addBack(Player player, Inventory inventory) {
        inventory.setItem(SetupEditorMenu.SLOT_BACK, SetupEditorMenu.item(player,
                SetupEditorMenu.mat(SetupEditorMenu.isLegacyVersion(), "ARROW", "ARROW", "ARROW"),
                SetupEditorPaths.MENU_BACK, SetupEditorPaths.LORE_CLOSE));
    }

    private static void show(Player player, Inventory inventory) {
        /* Swapping screens from inside a click handler upsets the client, so do it next tick. */
        Bukkit.getScheduler().runTask(BedWars.plugin, () -> {
            if (!player.isOnline()) return;
            player.closeInventory();
            player.openInventory(inventory);
        });
    }

    private static void close(Player player) {
        Bukkit.getScheduler().runTask(BedWars.plugin, player::closeInventory);
    }

    private static void dispatch(Player player, String arguments) {
        String command = BedWars.mainCmd + " " + arguments;
        Bukkit.getScheduler().runTask(BedWars.plugin, () -> Bukkit.dispatchCommand(player, command));
    }

    /**
     * Run a setup sub command next tick, then reopen the screen so it shows the new config.
     *
     * @param player    builder.
     * @param arguments sub command and arguments, without the main command label.
     * @param reopen    screen to reopen once the command ran.
     */
    private static void dispatchThen(Player player, String arguments, Runnable reopen) {
        String command = BedWars.mainCmd + " " + arguments;
        Bukkit.getScheduler().runTask(BedWars.plugin, () -> {
            Bukkit.dispatchCommand(player, command);
            if (player.isOnline()) {
                reopen.run();
            }
        });
    }
}
