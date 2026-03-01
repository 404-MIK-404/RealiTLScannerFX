package com.mik.scanner.reality.tls.fx.controller;


import javafx.application.HostServices;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TextField;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class HomeController implements Initializable {

    @Setter
    private HostServices hostServices;

    @FXML
    private CheckBox settingVerboseCheckBox;

    @FXML
    private CheckBox settingDefaultPortCheckBox;

    @FXML
    private TextField scannerAdressTextField;

    @FXML
    private TextField portTextField;

    @FXML
    private TextField timeoutTextField;

    @FXML
    private TextField countThreadTextField;

    @FXML
    private TextField scannerUrlTextField;

    @FXML
    private TextField outputDirectoryPathTextField;

    @FXML
    private Button outputDirectoryButton;

    @FXML
    private Hyperlink githubRepositoryLink;


    @FXML
    protected void onClickActionGitHubRepositoryScanner() {
        hostServices.showDocument(
                "https://github.com/XTLS/RealiTLScanner"
        );
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.onEventOnChangeCheckBox();
    }





    private void onEventOnChangeCheckBox() {
        this.settingVerboseCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {

        });
        this.settingDefaultPortCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {

        });
    }


}