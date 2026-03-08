package com.mik.scanner.reality.tls.fx.loader;


import com.mik.scanner.reality.tls.fx.model.enums.View;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;

@Component
@AllArgsConstructor
public class SpringFxLoader {


    private final SpringFxLocalizationLoader springFxLocalizationLoader;

    private final SpringFxStyleLoader springFxStyleLoader;

    private final ApplicationContext context;

    public void loadScene(Stage stage, View view) {

    }


    private Stage createStage(Stage stage,Scene scene,View view) {
        if (stage == null) {
            stage = new Stage();
        }
        stage.setScene(scene);
        stage.setTitle(view.getTitle());
        stage.show();
        return stage;
    }

    private Scene createScene(View view) throws IOException {
        URL urlFxmlPath = getClass().getResource(view.getFxmlPath());
        FXMLLoader fxmlLoader = new FXMLLoader(urlFxmlPath);
        fxmlLoader.setControllerFactory(context::getBean);
        Parent root = fxmlLoader.load();
        return new Scene(root);
    }

}
