package com.mik.scanner.reality.tls.fx;


import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.service.SessionService;
import com.mik.scanner.reality.tls.fx.view.controller.HomeController;
import com.mik.scanner.reality.tls.fx.loader.SpringFxLoader;
import javafx.application.Application;
import javafx.application.HostServices;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import javax.swing.*;
import java.io.IOException;

@SpringBootApplication()
public class RealiTLScannerApplication extends Application {

    private ConfigurableApplicationContext context;

    private SessionService sessionService;

    private SpringFxLoader springFxLoader;


    @Override
    public void start(Stage stage) {
        springFxLoader.loadStage(stage, View.HOME);
    }

    @Override
    public void init() throws Exception {
        super.init();
        initContext();
    }

    @Override
    public void stop() throws Exception {
        context.close();
        sessionService.onSaveSession();
        super.stop();
    }

    @Bean
    public HostServices hostServices() {
        return this.getHostServices();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

    private void initContext() {
        context = SpringApplication.run(RealiTLScannerApplication.class);
        sessionService = context.getBean(SessionService.class);
        springFxLoader = context.getBean(SpringFxLoader.class);
    }

}
