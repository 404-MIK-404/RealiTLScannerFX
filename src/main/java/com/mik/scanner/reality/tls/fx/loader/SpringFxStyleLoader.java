package com.mik.scanner.reality.tls.fx.loader;

import com.mik.scanner.reality.tls.fx.model.enums.View;
import javafx.scene.Scene;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.List;

@Component
@AllArgsConstructor
public class SpringFxStyleLoader {

    private static final String STYLES_FOLDER = "/styles/";

    private static final String DEFAULT_STYLE_CSS = STYLES_FOLDER + "style.css";


    public void loadStyles(Scene scene, View view) {
        if (scene == null) return;
        List<String> styles = List.of(DEFAULT_STYLE_CSS, STYLES_FOLDER + view.getCssPath());
        styles.forEach(style -> {
            URL resource = getClass().getResource(style);
            if (resource == null) return;
            String urlStyleClass = resource.toExternalForm();
            if (!scene.getStylesheets().contains(urlStyleClass)) {
                scene.getStylesheets().add(urlStyleClass);
            }
        });
    }


}
