/*
 * Copyright (C) 2026, Claus Nielsen, clausn999@gmail.com
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along
 * with this program; if not, write to the Free Software Foundation, Inc.,
 * 51 Franklin Street, Fifth Floor, Boston, MA 02110-1301 USA.
 */
package dk.clanie.core.translation;

@FunctionalInterface
public interface Translator {


	/**
	 * Translates the given key into a human-readable string. If the key is not found, it returns the key itself.
	 *
	 * @param key The key to translate
	 * @param params Optional parameters to inject into the translated string, if it contains placeholders (e.g. {0}, {1}, etc.)
	 * @return The translated string, or the key itself if not found
	 */
	String get(String key, Object... params);


	/**
	 * Returns a new Translator that will prefix all keys with the given string.
	 *
	 * @param string The prefix to add to all keys
	 * @return A new Translator that will prefix all keys with the given string
	 */
	default Translator prefixing(String prefix) {
		return (key, params) -> get(prefix + "." + key, params);
	}


}
