package com.mik.scanner.reality.tls.fx.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.Locale;


@Getter
public class ChangeLanguageEvent extends ApplicationEvent {

    private Locale locale;

    public ChangeLanguageEvent(final Object source, final String language) {
        super(source);
        locale = new Locale(language);
    }

}
