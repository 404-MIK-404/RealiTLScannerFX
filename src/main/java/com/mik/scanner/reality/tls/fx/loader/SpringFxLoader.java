package com.mik.scanner.reality.tls.fx.loader;


import com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAroundTracking;
import com.mik.scanner.reality.tls.fx.factory.SceneFxFactory;
import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.register.SceneFxRegistry;
import com.mik.scanner.reality.tls.fx.service.I18nService;
import com.mik.scanner.reality.tls.fx.service.IconService;
import com.mik.scanner.reality.tls.fx.service.SessionService;
import com.mik.scanner.reality.tls.fx.util.AlterUtils;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.image.WritableImage;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.kordamp.ikonli.javafx.FontIcon;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;


@Component
@RequiredArgsConstructor
public class SpringFxLoader {

    private final SceneFxFactory sceneFxFactory;

    private final SceneFxRegistry sceneFxRegistry;

    private final SessionService sessionService;

    private final I18nService i18nService;

    private final IconService iconService;

    public void loadStage(Stage stage, final View view) {
        if (!sceneFxRegistry.isContainsKey(view)) {
            Scene scene = createScene(view);
            createStage(stage,scene,view);
        }
    }

    public void loadStage(final View view) {
        if (!sceneFxRegistry.isContainsKey(view)) {
            Scene scene = createScene(view);
            createStage(null,scene,view);
        }
    }

    @LoggingAroundTracking
    private Scene createScene(final View view) {
        try {
            return sceneFxFactory.createScene(sessionService.session,view);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void createStage(Stage stage,Scene scene,View view) {
        if (stage == null) stage = new Stage();
        stage.setScene(scene);
        onEventStageClosed(stage,view);
        onTitleChangeLocalization(stage,view);
        onCloseStage(stage,view);
        addIconStage(stage,view);
        addStageToRegistry(stage,view);
        stage.show();
    }

    private void addIconStage(Stage stage,View view) {
        String pathIcon = view.getPathIcon();
        if (pathIcon != null && !pathIcon.isEmpty()) {
            stage.getIcons().add(iconService.get(pathIcon));
        }
    }

    private void addStageToRegistry(Stage stage,View view) {
        if (!sceneFxRegistry.isContainsKey(view)) {
            sceneFxRegistry.addStage(stage, view);
        }
    }

    private void onCloseStage(Stage stage,View view) {
        stage.setOnCloseRequest(event -> {
            if (view.isClosedApplication()) {
                Optional<ButtonType> result = AlterUtils.buildAlter(Alert.AlertType.CONFIRMATION,
                        i18nService.get("alter.exit.title"),
                        i18nService.get("alter.exit.header-text"),
                        i18nService.button("alter.exit.button.name.yes", ButtonBar.ButtonData.YES),
                        i18nService.button("alter.exit.button.name.no", ButtonBar.ButtonData.NO)
                );
                result.ifPresent(resultRes -> {
                    if (resultRes.getButtonData() == ButtonBar.ButtonData.YES) Platform.exit();
                    event.consume();
                });
            }
        });
    }

    private void onEventStageClosed(Stage stage,View view) {
        stage.setOnHidden(event -> {
            sceneFxRegistry.deleteStageByView(view);
        });
    }

    private void onTitleChangeLocalization(Stage stage, View view) {
        stage.titleProperty().bind(
                Bindings.createStringBinding(
                        () -> i18nService.get(view.getTitle()),
                        i18nService.getObjectPropertyResourceBundle()
                )
        );
    }
}
