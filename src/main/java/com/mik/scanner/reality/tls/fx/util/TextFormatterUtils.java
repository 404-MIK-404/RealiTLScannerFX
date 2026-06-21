package com.mik.scanner.reality.tls.fx.util;

import javafx.scene.control.TextFormatter;
import javafx.util.converter.IntegerStringConverter;

public final class TextFormatterUtils {

    private TextFormatterUtils() {}


    public static TextFormatter<Integer> integerRangeFormatter(int defaultValue, int min, int max) {
        return new TextFormatter<>(new IntegerStringConverter(), defaultValue, change -> {
            try {
                String newText = change.getControlNewText();
                if (newText.isEmpty()) return change;
                int value = Integer.parseInt(newText);
                if (value >= min && value <= max) return change;
                return null;
            } catch (NumberFormatException e) {
                return null;
            }
        });
    }

    public static TextFormatter<String> scannerAddressTextFormatter() {
        return new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (!newText.matches("[\\d\\.]*")) {
                return null;
            }
            String[] parts = newText.split("\\.", -1);
            if (parts.length > 4) return null;
            for (String part : parts) {
                if (part.length() > 3) return null;
                if (!part.isEmpty()) {
                    if (Integer.parseInt(part) > 255) return null;
                }
            }
            return change;
        });
    }

}
