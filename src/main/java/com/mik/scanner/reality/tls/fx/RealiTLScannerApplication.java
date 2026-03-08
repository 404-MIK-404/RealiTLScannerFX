package com.mik.scanner.reality.tls.fx;


import com.mik.scanner.reality.tls.fx.controller.HomeController;
import com.mik.scanner.reality.tls.fx.loader.SpringFxLoader;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication()
public class RealiTLScannerApplication extends Application {

    private ConfigurableApplicationContext applicationContext;


    @Override
    public void start(Stage stage) throws Exception {
        applicationContext = SpringApplication.run(RealiTLScannerApplication.class);
        SpringFxLoader loader = applicationContext.getBean(SpringFxLoader.class);



        FXMLLoader fxmlLoader = new FXMLLoader(RealiTLScannerApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
        HomeController controller = fxmlLoader.getController();
        controller.setHostServices(getHostServices());
    }

    @Override
    public void stop() throws Exception {
        applicationContext.close();
        super.stop();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

}
