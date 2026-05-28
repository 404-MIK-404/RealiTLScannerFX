package com.mik.scanner.reality.tls.fx.loader;


import com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAroundTracking;
import com.mik.scanner.reality.tls.fx.factory.SceneFxFactory;
import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.register.SceneFxRegistry;
import com.mik.scanner.reality.tls.fx.service.SessionService;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
@RequiredArgsConstructor
public class SpringFxLoader {

    private final SceneFxFactory sceneFxFactory;

    private final SceneFxRegistry sceneFxRegistry;

    private final SessionService sessionService;

    public void loadStage(Stage stage, final View view) {
        Scene scene = createScene(view);
        createStage(stage,scene,view);
    }

    public void loadStage(final View view) {
        Scene scene = createScene(view);
        createStage(null,scene,view);
    }

    @LoggingAroundTracking
    private Scene createScene(final View view) {
        try {
            return sceneFxFactory.createScene(sessionService.getSession(),view);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void createStage(Stage stage,Scene scene,View view) {
        if (stage == null) stage = new Stage();
        stage.setScene(scene);
        stage.setTitle(view.getTitle());
        onEventStageClosed(stage,view);
        addStageToRegistry(stage,view);
        stage.show();
    }


    private void addStageToRegistry(Stage stage,View view) {
        if (!sceneFxRegistry.isContainsKey(view)) {
            sceneFxRegistry.addStage(stage, view);
        }
    }


    private void onEventStageClosed(Stage stage,View view) {
        stage.setOnHidden(event -> {
            sceneFxRegistry.deleteStageByView(view);
        });
    }

    private void onTitleChangeLocalization(Stage stage, View view) {
        /*
        stage.titleProperty().bind(
                Bindings.createStringBinding(
                        () -> i18nService.get(view.getTitle()),
                        i18nService.bundleProperty()
                )
        );

         */
    }

    private void addIconStage(Stage stage,View view) {
        /*
        String pathIcon = view.getIconPath();
        if (pathIcon != null && !pathIcon.isEmpty()) {
            stage.getIcons().add(iconService.get(pathIcon));
        }

         */
    }

}
