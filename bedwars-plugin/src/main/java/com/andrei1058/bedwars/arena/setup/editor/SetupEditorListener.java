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
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

/**
 * Drives the arena setup editor: opens screens from the menu book and turns clicks into
 * {@code /bw} setup sub commands.
 */
public class SetupEditorListener implements Listener {

    /**
     * Open the main menu when the builder right clicks the menu book.
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Player player = e.getPlayer();
        if (SetupSession.getSession(player.getUniqueId()) == null) return;
        if (!SetupEditorItems.isEditorTool(player, SetupEditorItems.SLOT_MENU)) return;
        ItemStack hand = BedWars.nms.getItemInHand(player);
        if (hand == null || hand.getType() == Material.AIR) return;
        /* Compare by type so a different stack of the same item never opens the menu. */
        if (hand.getType() != player.getInventory().getItem(SetupEditorItems.SLOT_MENU).getType()) return;
        e.setCancelled(true);
        SetupEditorMenu.openMain(player);
    }

    /**
     * Handle clicks inside editor inventories and block moving editor tools in other inventories.
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) return;
        Player player = (Player) e.getWhoClicked();

        Inventory top = e.getView().getTopInventory();
        /* Editor screens are always server controlled. */
        if (top.getHolder() instanceof SetupEditorHolder) {
            e.setCancelled(true);
            if (e.getClickedInventory() == null) return;
            if (!e.getClickedInventory().equals(top)) {
                /* Clicking inside the builder's own inventory while a screen is open. */
                blockEditorToolMove(e, player);
                return;
            }
            dispatch((SetupEditorHolder) top.getHolder(), player, e.getRawSlot());
            return;
        }

        blockEditorToolMove(e, player);
    }

    /**
     * Block dragging editor tools around outside the editor screens.
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onDrag(InventoryDragEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) return;
        Player player = (Player) e.getWhoClicked();
        Inventory top = e.getView().getTopInventory();
        if (top.getHolder() instanceof SetupEditorHolder) {
            e.setCancelled(true);
            return;
        }
        if (SetupSession.getSession(player.getUniqueId()) == null) return;
        for (int rawSlot : e.getRawSlots()) {
            int slot = rawSlot - top.getSize();
            if (slot < 0) continue;
            if (!isEditorToolSlot(slot)) continue;
            e.setCancelled(true);
            return;
        }
    }

    private void blockEditorToolMove(InventoryClickEvent e, Player player) {
        if (SetupSession.getSession(player.getUniqueId()) == null) return;
        if (e.getClickedInventory() == null) return;
        /* Raw slots count the top inventory first, so only trust getSlot() for the player inventory. */
        if (!e.getClickedInventory().equals(player.getInventory())) return;
        if (!isEditorToolSlot(e.getSlot())) return;
        e.setCancelled(true);
    }

    private boolean isEditorToolSlot(int rawSlot) {
        return rawSlot == SetupEditorItems.SLOT_MENU
                || rawSlot == SetupEditorItems.SLOT_ALIGN_ANGLE
                || rawSlot == SetupEditorItems.SLOT_ALIGN_LOCATION;
    }

    private void dispatch(SetupEditorHolder holder, Player player, int slot) {
        SetupSession session = SetupSession.getSession(player.getUniqueId());
        if (session == null) {
            player.closeInventory();
            player.sendMessage(SetupEditorLang.get(player, SetupEditorPaths.NO_SESSION));
            return;
        }
        switch (holder.getType()) {
            case MAIN:
                handleMain(player, session, slot);
                break;
            case TEAMS:
                SetupEditorSubMenus.handleTeamsClick(player, session, slot);
                break;
            case TEAM_BED:
                SetupEditorSubMenus.handleTeamPickClick(player, session, holder, slot, "setBed");
                break;
            case TEAM_SPAWN:
                SetupEditorSubMenus.handleTeamPickClick(player, session, holder, slot, "setSpawn");
                break;
            case GENERATORS:
                SetupEditorSubMenus.handleGeneratorsClick(player, session, slot);
                break;
            case TYPE:
                SetupEditorSubMenus.handleTypeClick(player, slot);
                break;
            default:
                break;
        }
    }

    private void handleMain(Player player, SetupSession session, int slot) {
        String arena = session.getWorldName();
        switch (slot) {
            case SetupEditorMenu.SLOT_LOBBY:
                close(player);
                run(player, "setWaitingSpawn");
                break;
            case SetupEditorMenu.SLOT_SPECTATOR:
                close(player);
                run(player, "setSpectSpawn");
                break;
            case SetupEditorMenu.SLOT_WAITING_POS1:
                close(player);
                run(player, "waitingPos 1");
                break;
            case SetupEditorMenu.SLOT_WAITING_POS2:
                close(player);
                run(player, "waitingPos 2");
                break;
            case SetupEditorMenu.SLOT_TEAMS:
                SetupEditorSubMenus.openTeams(player, session);
                break;
            case SetupEditorMenu.SLOT_BED:
                SetupEditorSubMenus.openTeamPick(player, session, SetupEditorMenuType.TEAM_BED);
                break;
            case SetupEditorMenu.SLOT_SPAWN:
                SetupEditorSubMenus.openTeamPick(player, session, SetupEditorMenuType.TEAM_SPAWN);
                break;
            case SetupEditorMenu.SLOT_SHOP:
                /* The setup sub command detects the nearest team by itself. */
                close(player);
                run(player, "setShop");
                break;
            case SetupEditorMenu.SLOT_UPGRADE:
                close(player);
                run(player, "setUpgrade");
                break;
            case SetupEditorMenu.SLOT_GENERATORS:
                SetupEditorSubMenus.openGenerators(player, session);
                break;
            case SetupEditorMenu.SLOT_TYPE:
                SetupEditorSubMenus.openType(player, session);
                break;
            case SetupEditorMenu.SLOT_SAVE:
                close(player);
                run(player, "save");
                break;
            case SetupEditorMenu.SLOT_ENABLE:
                /* Enabling needs a saved arena config, so save first and enable once the world is released. */
                close(player);
                runAll(player, new long[]{0L, 40L}, "save", "enableArena " + arena);
                break;
            case SetupEditorMenu.SLOT_DISABLE:
                close(player);
                runAll(player, new long[]{0L, 40L}, "save", "disableArena " + arena);
                break;
            case SetupEditorMenu.SLOT_BACK:
                close(player);
                break;
            default:
                break;
        }
    }

    private void close(Player player) {
        Bukkit.getScheduler().runTask(BedWars.plugin, player::closeInventory);
    }

    private void run(Player player, String arguments) {
        String command = BedWars.mainCmd + " " + arguments;
        Bukkit.getScheduler().runTask(BedWars.plugin, () -> Bukkit.dispatchCommand(player, command));
    }

    /**
     * Run several setup commands at the given tick delays, skipping any once the player left.
     * <p>
     * {@code save} ends the setup session and teleports the builder away, so anything that has to
     * run after it must be dispatched later rather than in the same tick.
     *
     * @param player    builder.
     * @param delays    tick delay per command, same length as {@code arguments}.
     * @param arguments sub command and arguments, without the main command label.
     */
    private void runAll(Player player, long[] delays, String... arguments) {
        for (int i = 0; i < arguments.length; i++) {
            if (i >= delays.length) return;
            String argument = arguments[i];
            Bukkit.getScheduler().runTaskLater(BedWars.plugin, () -> {
                if (!player.isOnline()) return;
                Bukkit.dispatchCommand(player, BedWars.mainCmd + " " + argument);
            }, delays[i]);
        }
    }
}
