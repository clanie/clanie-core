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
 * Gives statically-constructed code access to the {@link Translator} bean.
 * <p>
 * Intended for objects Spring does not create - manually instantiated UI
 * components and the like. Anything Spring builds should inject
 * {@link Translator} instead.
 * <p>
 * The bean is created eagerly by the clanie-core auto-configuration so the
 * static reference is populated before application code runs. Code that may
 * run earlier still should use {@link LazilyInitializingTranslator}.
 */
public class TranslatorProvider {

	private static Translator translator;


	public TranslatorProvider(Translator translator) {
		TranslatorProvider.translator = translator;
	}


	public static Translator getTranslator() {
		return translator;
	}


	public static Translator getPrefixingTranslator(String prefix) {
		return translator.prefixing(prefix);
	}


}
