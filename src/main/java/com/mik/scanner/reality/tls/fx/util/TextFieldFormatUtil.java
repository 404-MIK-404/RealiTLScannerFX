package com.mik.scanner.reality.tls.fx.util;



public final class TextFieldFormatUtil {

    private final String PATTERN_IP = "^\\d{0,3}(\\.\\d{0,3}){0,3}$";

    public boolean isValidIp(final String ip) {
        return ip.matches(PATTERN_IP);
    }


}
