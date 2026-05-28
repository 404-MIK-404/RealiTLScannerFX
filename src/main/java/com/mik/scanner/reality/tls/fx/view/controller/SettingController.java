package com.mik.scanner.reality.tls.fx.view.controller;


import com.jfoenix.controls.JFXToggleButton;
import com.mik.scanner.reality.tls.fx.view.component.ChoiceBoxLanguageStringConverter;
import com.mik.scanner.reality.tls.fx.viewmodel.SettingViewModel;
import javafx.application.HostServices;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class SettingController implements Initializable {


    private final HostServices hostServices;

    @FXML
    private ChoiceBox<String> choiceBoxLanguages;

    @FXML
    private Slider sliderTextSize;

    @FXML
    private TextField textFieldPathTool;

    @FXML
    private JFXToggleButton themeToggleButton;

    @FXML
    private Hyperlink linkRealiTLScanner;

    private final SettingViewModel settingViewModel;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        choiceBoxLanguages.setConverter(new ChoiceBoxLanguageStringConverter());
        initElement();
    }


    @FXML
    protected void onClickFindFileTool() {
        System.out.println("onClickFindFileTool");
    }

    @FXML
    protected void onClickOpenLinkProject() {
        hostServices.showDocument(
                linkRealiTLScanner.getEllipsisString()
        );
    }

    @FXML
    protected void onClickCloseSetting() {
        Stage stage = (Stage) textFieldPathTool.getScene().getWindow();
        stage.close();
    }

    @FXML
    protected void onClickOpenLogs() throws IOException {
        settingViewModel.openLogs();
    }

    private void initElement() {
        initValueFromSession();
        initEventsElements();
        initDefaultValues();
    }

    private void initValueFromSession() {
        sliderTextSize.setValue(settingViewModel.textSizeProperty().getValue());
        choiceBoxLanguages.setValue(settingViewModel.languageProperty().getValue());
        textFieldPathTool.setText(settingViewModel.pathToolProperty().getValue());
        themeToggleButton.setSelected(settingViewModel.darkModeProperty().getValue());
    }

    private void initEventsElements() {
        sliderTextSize.valueProperty().bindBidirectional(
                settingViewModel.textSizeProperty()
        );

        choiceBoxLanguages.valueProperty().bindBidirectional(
                settingViewModel.languageProperty()
        );

        textFieldPathTool.textProperty().bindBidirectional(
                settingViewModel.pathToolProperty()
        );

        themeToggleButton.selectedProperty().bindBidirectional(
                settingViewModel.darkModeProperty()
        );
    }

    private void initDefaultValues() {
        sliderTextSize.setMin(10);
        sliderTextSize.setMax(20);
        choiceBoxLanguages.setItems(FXCollections.observableArrayList("eng", "ru"));
    }


}
