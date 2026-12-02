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
import com.andrei1058.bedwars.support.paper.TeleportManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

/**
 * Runs the two snapping tools held by the builder.
 */
public class SetupEditorAlignListener implements Listener {

    /**
     * Snap the builder's view or position when a tool is right clicked.
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Player player = e.getPlayer();
        if (SetupSession.getSession(player.getUniqueId()) == null) return;

        ItemStack hand = BedWars.nms.getItemInHand(player);
        if (hand == null || hand.getType() == Material.AIR) return;

        if (isHolding(player, hand, SetupEditorItems.SLOT_ALIGN_ANGLE)) {
            e.setCancelled(true);
            alignAngle(player);
            return;
        }

        if (isHolding(player, hand, SetupEditorItems.SLOT_ALIGN_LOCATION)) {
            e.setCancelled(true);
            alignLocation(player);
        }
    }

    private boolean isHolding(Player player, ItemStack hand, int slot) {
        if (!SetupEditorItems.isEditorTool(player, slot)) return false;
        ItemStack tool = player.getInventory().getItem(slot);
        return tool != null && tool.getType() == hand.getType();
    }

    /**
     * Snap the builder's yaw and pitch, then teleport so the client accepts the new view.
     */
    private void alignAngle(Player player) {
        Location location = player.getLocation().clone();
        location.setYaw(SetupAlign.snapYaw(location.getYaw()));
        location.setPitch(SetupAlign.snapPitch(location.getPitch()));
        TeleportManager.teleport(player, location);
    }

    /**
     * Snap the builder's X and Z to the nearest half block, then teleport.
     */
    private void alignLocation(Player player) {
        Location location = player.getLocation().clone();
        location.setX(SetupAlign.snapHorizontal(location.getX()));
        location.setZ(SetupAlign.snapHorizontal(location.getZ()));
        TeleportManager.teleport(player, location);
    }
}
