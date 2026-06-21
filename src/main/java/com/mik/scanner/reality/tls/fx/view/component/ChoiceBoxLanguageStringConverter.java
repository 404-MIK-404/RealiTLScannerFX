package com.mik.scanner.reality.tls.fx.view.component;

import javafx.util.StringConverter;

import java.util.Locale;


public class ChoiceBoxLanguageStringConverter extends StringConverter<String> {

    @Override
    public String toString(String value) {
        if (value == null || value.isBlank()) {
            return "Default language";
        }
        Locale locale = Locale.forLanguageTag(value);
        String displayLanguage = locale.getDisplayLanguage(locale);
        String nameDisplay = displayLanguage.substring(0,1).toUpperCase() + displayLanguage.substring(1);
        return String.format("%s - %s", nameDisplay, locale.getLanguage());
    }

    @Override
    public String fromString(String s) {
        if (s == null || !s.contains("-")) return "";
        String[] parts = s.split("-");
        if (parts.length != 2) return Locale.ROOT.getLanguage();
        return parts[1].trim();
    }


}
