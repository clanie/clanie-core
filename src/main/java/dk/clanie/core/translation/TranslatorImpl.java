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

import java.util.Locale;

import org.springframework.context.MessageSource;

import dk.clanie.core.concurrent.LocaleContextPropagator;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TranslatorImpl implements Translator {

	private final MessageSource messageSource;
	private final LocaleContextPropagator localeContextPropagator;


	@Override
	public String get(String key, Object... params) {
		Locale locale = localeContextPropagator.capture();
		return messageSource.getMessage(key, params, locale);
	}


}
