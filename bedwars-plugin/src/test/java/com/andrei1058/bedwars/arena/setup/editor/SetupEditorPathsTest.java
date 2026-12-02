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

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertTrue;

/**
 * Guards the editor language paths against YAML shape mistakes.
 * <p>
 * Bukkit turns {@code a.b} into a configuration section as soon as {@code a.b.c} is written, so a
 * key must never be the parent of another key. That bug put
 * {@code MemorySection[path='setup-editor.menu.lobby', root='YamlConfiguration']} on a menu item.
 */
public class SetupEditorPathsTest {

    @Test
    public void noPathIsParentOfAnother() {
        List<String> keys = readKeys();
        assertTrue("no editor language keys were found", keys.size() > 0);

        List<String> collisions = new ArrayList<>();
        for (String parent : keys) {
            for (String child : keys) {
                if (parent.equals(child)) continue;
                if (child.startsWith(parent + ".")) {
                    collisions.add(parent + " is a parent of " + child);
                }
            }
        }
        assertTrue("editor language keys must not nest: " + collisions, collisions.isEmpty());
    }

    @Test
    public void noDuplicatePathValues() {
        Map<String, String> seen = new HashMap<>();
        List<String> duplicates = new ArrayList<>();
        List<String> keys = readKeys();
        for (String key : keys) {
            String previous = seen.put(key, key);
            if (previous != null) {
                duplicates.add(key);
            }
        }
        assertTrue("duplicate editor language keys: " + duplicates, duplicates.isEmpty());
    }

    /**
     * Collect every string constant declared on {@link SetupEditorPaths}.
     */
    private List<String> readKeys() {
        List<String> keys = new ArrayList<>();
        for (Field field : SetupEditorPaths.class.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) continue;
            if (field.getType() != String.class) continue;
            try {
                field.setAccessible(true);
                Object value = field.get(null);
                if (value instanceof String) {
                    keys.add((String) value);
                }
            } catch (IllegalAccessException ignored) {
                /* every field is public, this cannot happen */
            }
        }
        return keys;
    }
}
