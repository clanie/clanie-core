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

/**
 * A Translator implementation that lazily initializes the underlying
 * Translator when the first translation is requested.
 *
 * TranslatorProvider.getPrefixingTranslator will throw an NPE if
 * Spring has not yet initialized the Translator bean, which can
 * happen if this class is used in a static context (e.g. in a static
 * initializer or in a static field initializer).
 * By lazily initializing the Translator, we can avoid this issue and
 * ensure that the Translator is only initialized when it is actually needed.
 */
public class LazilyInitializingTranslator implements Translator {

	private Translator translator = null;
	private String prefix;


	public LazilyInitializingTranslator(String prefix) {
		this.prefix = prefix;
	}


	@Override
	public String get(String key, Object... params) {
		if (translator == null) {
			translator = TranslatorProvider.getPrefixingTranslator(prefix);
		}
		return translator.get(key, params);
	}


}
