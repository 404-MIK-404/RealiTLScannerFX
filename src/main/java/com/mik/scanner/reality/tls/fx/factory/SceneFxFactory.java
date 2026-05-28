package com.mik.scanner.reality.tls.fx.factory;


import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import com.mik.scanner.reality.tls.fx.loader.SpringFxStyleLoader;
import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@AllArgsConstructor
public class SceneFxFactory {

    private final SpringFxLocalizationLoader springFxLocalizationLoader;

    private final SpringFxStyleLoader springFxStyleLoader;

    private final ApplicationContext context;

    public Scene createScene(UserSession session, final View view) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(view.getFxmlPath()));
        springFxLocalizationLoader.onLoadLocalizationScene(session.getLanguage(),fxmlLoader);
        fxmlLoader.setControllerFactory(context::getBean);
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        springFxStyleLoader.applyStyles(session,scene);
        springFxLocalizationLoader.applyLocalizationBindings(scene);
        return scene;
    }


}
