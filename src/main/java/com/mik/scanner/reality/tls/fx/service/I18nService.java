package com.mik.scanner.reality.tls.fx.service;

import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.property.ObjectProperty;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.ResourceBundle;

@Service
@AllArgsConstructor
public class I18nService {


    private final SpringFxLocalizationLoader loader;


    public String get(String key) {
        return loader.textByKey(key);
    }

    public String get(String key, Object... args) {
        String pattern = get(key);
        return MessageFormat.format(pattern, args);
    }

    public ObjectProperty<ResourceBundle> getObjectPropertyResourceBundle() {
        return loader.getResourceBundleProperty();
    }

    public ButtonType button(String key, ButtonBar.ButtonData button) {
        return new ButtonType(loader.textByKey(key), button);
    }

}
