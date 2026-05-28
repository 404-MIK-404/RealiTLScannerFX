package com.mik.scanner.reality.tls.fx.loader;

import com.mik.scanner.reality.tls.fx.i18n.BindingStrategyI18n;
import com.mik.scanner.reality.tls.fx.service.SettingService;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.control.ToolBar;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;

import java.util.*;

@Component
@AllArgsConstructor
public class SpringFxLocalizationLoader {


    private final String DEFAULT_PATH_LOCALIZATION_SCENE = "localization.scene";

    private final Map<Class<?>, BindingStrategyI18n> bindingStrategies;

    @Getter
    private final ObjectProperty<ResourceBundle> resourceBundleProperty =
            new SimpleObjectProperty<>(ResourceBundle.getBundle(DEFAULT_PATH_LOCALIZATION_SCENE, Locale.getDefault()));


    private final SettingService settingService;

    @PostConstruct
    public void init() {
        settingService.getLanguage().addListener((observable, oldValue, newValue) -> {
            System.out.println("FROM SPRING FX LOCALIZATION LOADER: " + resourceBundleProperty.get());
            //Locale locale = new Locale(newValue);
            //setLocale(locale);
        });
    }



    public void onLoadLocalizationScene(String language, FXMLLoader fxmlLoader) {
        Locale locale = Objects.isNull(language) ? Locale.ROOT : new Locale(language);
        setLocale(locale);
        fxmlLoader.setResources(resourceBundleProperty.get());
    }

    public void applyLocalizationBindings(Scene scene) {
        ArrayDeque<Node> nodes = new ArrayDeque<>();
        nodes.push(scene.getRoot());
        while (!nodes.isEmpty()) {
            Node node = nodes.pop();
            processLocalizationBindingElement(node);
            if (node instanceof Parent) {
                nodes.addAll(((Parent) node).getChildrenUnmodifiable());
            }
            if (node instanceof ToolBar) {
                ToolBar toolBar = (ToolBar) node;
                nodes.addAll(toolBar.getItems());
            }
            if (node instanceof MenuBar menuBar) {
                bindingStrategies.get(menuBar.getClass())
                        .bind(node,this,"");
            }
        }
    }

    public ResourceBundle getResourceBundle() {
        return resourceBundleProperty.get();
    }

    public void setLocale(Locale locale) {
        ResourceBundle newBundle = ResourceBundle.getBundle(DEFAULT_PATH_LOCALIZATION_SCENE, locale);
        resourceBundleProperty.set(newBundle);
    }

    public String textByKey(String key) {
        ResourceBundle bundle = resourceBundleProperty.get();
        return bundle.getString(key);
    }

    /*
    @EventListener(OnChangeLanguageEvent.class)
    public void onLanguageChanged(OnChangeLanguageEvent event) {
        setLocale(event.getLocale());
    }

     */

    private void processLocalizationBindingElement(Node node) {
        Object key = node.getUserData();
        if (key instanceof String) {
            String value = (String) key;
            if (!value.isEmpty()) {
                for (var entry : bindingStrategies.entrySet()) {
                    if (ClassUtils.isAssignable(entry.getKey(),node.getClass())) {
                        BindingStrategyI18n bindingStrategy = entry.getValue();
                        bindingStrategy.bind(node,this,value);
                    }
                }
            }
        }
    }

}
