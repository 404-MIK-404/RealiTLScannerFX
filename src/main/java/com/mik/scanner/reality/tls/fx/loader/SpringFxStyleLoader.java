package com.mik.scanner.reality.tls.fx.loader;


import atlantafx.base.theme.NordDark;
import atlantafx.base.theme.NordLight;
import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.register.SceneFxRegistry;
import com.mik.scanner.reality.tls.fx.service.SettingService;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import jakarta.annotation.PostConstruct;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.*;

@Component
@AllArgsConstructor
public class SpringFxStyleLoader {

    private static final String STYLES_FOLDER = "/styles/";

    private static final String DEFAULT_THEME_CSS = new NordLight().getUserAgentStylesheet();

    private static final String DARK_THEME_CSS = new NordDark().getUserAgentStylesheet();

    private final SettingService settingService;

    private final SceneFxRegistry sceneFxRegistry;

    @PostConstruct
    public void init() {
        settingService.getDarkMode().addListener((value, oldValue, newValue) -> {
            if (oldValue.equals(newValue)) return;
            Map<View,Stage> stages = sceneFxRegistry.getStageMap();
            onStageDarkThemeChanged(stages, newValue);
        });
        settingService.getTextSize().addListener((value, oldValue, newValue) -> {
            if (oldValue.equals(newValue)) return;
            Map<View, Stage> stages = sceneFxRegistry.getStageMap();
            Integer textSize = newValue.intValue();
            applyTextSizeStages(stages, textSize);
        });
    }

    public void applyStyles(UserSession session,Scene scene) {
        List<String> styles = new ArrayList<>(Arrays.asList(DEFAULT_THEME_CSS));
        styles.add(STYLES_FOLDER + "style.css");
        styles.forEach(style -> {
            URL resource = getClass().getResource(style);
            if (resource == null) return;
            String urlStyleClass = resource.toExternalForm();
            if (!scene.getStylesheets().contains(urlStyleClass)) {
                scene.getStylesheets().add(urlStyleClass);
            }
        });
        applyThemeToScene(scene, session.getDarkMode());
        applyTextSize(scene, session.getTextSize());
    }


    private void applyTextSize(Scene scene, int textSize) {
        if (scene == null || scene.getRoot() == null) return;
        scene.getRoot().setStyle("-fx-font-size: " + textSize + "pt;");
    }

    private void applyTextSizeStages(Map<View,Stage> stages, Integer textSize) {
        stages.forEach((view, stage) -> applyTextSize(stage.getScene(), textSize));
    }


    private void onStageDarkThemeChanged(Map<View,Stage> stages,boolean dark) {
        stages.forEach((view,stage) -> {
            Scene scene = stage.getScene();
            applyThemeToScene(scene, dark);
        });
    }


    private void applyThemeToScene(Scene scene,boolean dark) {
        String theme = dark ? DARK_THEME_CSS : DEFAULT_THEME_CSS;
        String needDeleteTheme = dark ? DEFAULT_THEME_CSS : DARK_THEME_CSS;
        URL urlDarkThemeCss = getClass().getResource(theme);
        String pathStyle = Objects.requireNonNull(urlDarkThemeCss).toExternalForm();
        boolean isHaveStyle = scene.getStylesheets().stream().anyMatch(vl -> vl.equals(theme));
        if (!isHaveStyle) scene.getStylesheets().add(pathStyle);
        scene.getStylesheets().removeIf(style -> style.contains(needDeleteTheme));
    }


}
