package com.mik.scanner.reality.tls.fx.view.controller;


import com.jfoenix.controls.JFXToggleButton;
import com.mik.scanner.reality.tls.fx.annotation.FieldValidation;
import com.mik.scanner.reality.tls.fx.events.ChangeTextSizeEvent;
import com.mik.scanner.reality.tls.fx.loader.SpringFxLoader;
import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.model.internal.RealityScannerSettingModel;
import com.mik.scanner.reality.tls.fx.service.I18nService;
import com.mik.scanner.reality.tls.fx.util.AlterUtils;
import com.mik.scanner.reality.tls.fx.util.DirectoryChooserUtils;
import com.mik.scanner.reality.tls.fx.validation.BeanValidation;
import com.mik.scanner.reality.tls.fx.viewmodel.HomeViewModel;
import javafx.application.HostServices;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.converter.IntegerStringConverter;
import lombok.RequiredArgsConstructor;
import org.controlsfx.validation.ValidationSupport;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class HomeController implements Initializable {

    private final HostServices hostServices;

    private final I18nService i18nService;

    @FXML
    private CheckBox settingVerboseCheckBox;

    @FXML
    private CheckBox settingDefaultPortCheckBox;

    @FXML
    @FieldValidation(field = "IP")
    private TextField scannerAddressTextField;

    @FXML
    @FieldValidation(field = "port")
    private TextField portTextField;

    @FXML
    @FieldValidation(field = "timeout")
    private TextField timeoutTextField;

    @FXML
    @FieldValidation(field = "thread")
    private TextField countThreadTextField;

    @FXML
    @FieldValidation(field = "URL")
    private TextField scannerUrlTextField;

    @FXML
    @FieldValidation(field = "pathDirectoryOut")
    private TextField outputDirectoryPathTextField;

    @FXML
    private VBox enterPanelVBox;

    @FXML
    private Button scanButton;

    @FXML
    private Button stopScanButton;

    @FXML
    private JFXToggleButton themeToggleButton;

    @FXML
    private HBox toolbarHBox;

    private final BeanValidation<RealityScannerSettingModel> beanValidation = new BeanValidation<>(this);

    private final ValidationSupport validationSupport = new ValidationSupport();

    private final SpringFxLoader loader;

    private final HomeViewModel homeViewModel;

    @FXML
    protected void onClickActionGitHubRepositoryScanner() {
        hostServices.showDocument(
                "https://github.com/XTLS/RealiTLScanner"
        );
    }

    @FXML
    protected void onClickPathDirectoryOutFile() {
        Stage stage = (Stage) outputDirectoryPathTextField.getScene().getWindow();
        String path = DirectoryChooserUtils.buildDirectoryChooser(stage, "Поиск папки")
                .orElseThrow(RuntimeException::new);
        outputDirectoryPathTextField.setText(path);
    }

    @FXML
    protected void onClickViewSettings() {
        loader.loadStage(View.SETTINGS);
    }

    @FXML
    protected void onClickViewFilters() {
        loader.loadStage(View.FILTERS);
    }

    @FXML
    protected void onClickScanButton() {
        scanButton.setDisable(true);
        stopScanButton.setDisable(false);
        enterPanelVBox.setDisable(true);
        toolbarHBox.setDisable(true);
    }

    @FXML
    protected void onClickStopScanButton() {
        scanButton.setDisable(false);
        stopScanButton.setDisable(true);
        enterPanelVBox.setDisable(false);
        toolbarHBox.setDisable(false);
    }

    @FXML
    protected void onClickCloseApplication() {
        Stage stage = (Stage) enterPanelVBox.getScene().getWindow();
        Optional<ButtonType> result = AlterUtils.buildAlter(Alert.AlertType.CONFIRMATION,
                i18nService.get("alter.exit.header-text"),
                i18nService.get("alter.exit.header-text"),
                i18nService.button("alter.exit.button.name.yes",ButtonBar.ButtonData.YES),
                i18nService.button("alter.exit.button.name.no", ButtonBar.ButtonData.NO)
        );
        result.ifPresent(resultRes -> {
            if (resultRes.getButtonData() != ButtonBar.ButtonData.YES) return;
            stage.close();
            stage.fireEvent(new WindowEvent(stage, WindowEvent.WINDOW_CLOSE_REQUEST));
        });
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initValueFromSession();
        onEventOnChangeCheckBox();
    }


    private void onEventOnChangeCheckBox() {

        RealityScannerSettingModel model = new RealityScannerSettingModel();

        validationSupport.registerValidator(
                scannerAddressTextField,
                false,
                (control, value) -> beanValidation.validate(model, control)
        );
        validationSupport.registerValidator(
                portTextField,
                false,
                (control, value) -> beanValidation.validate(model, control)
        );
        validationSupport.registerValidator(
                timeoutTextField,
                false,
                (control, value) -> beanValidation.validate(model, control)
        );
        validationSupport.registerValidator(
                countThreadTextField,
                false,
                (control, value) -> beanValidation.validate(model, control)
        );

/*
        this.settingVerboseCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            model.setUseVerbose(newValue);
            validationSupport.revalidate();
        });
        this.timeoutTextField.textProperty().addListener((observable, oldValue, newValue) -> {
           model.setTimeout(newValue.isEmpty() ? null : Integer.parseInt(newValue));
           validationSupport.revalidate();
        });
        this.countThreadTextField.textProperty().addListener((observable, oldValue, newValue) -> {
           model.setThread(newValue.isEmpty() ? null : Integer.parseInt(newValue));
           validationSupport.revalidate();
        });
        this.settingDefaultPortCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            this.portTextField.setDisable(!newValue);
            if (!newValue) this.portTextField.setText("443");
            validationSupport.revalidate();
        });
        this.portTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            model.setPort(Integer.parseInt(newValue));
            validationSupport.revalidate();
        });
        countThreadTextField.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 1,change -> {
            String newText = change.getControlNewText();
            if (newText.isEmpty()) {
                return change;
            }
            if (newText.matches("\\d{0,1}")) {
                int value = Integer.parseInt(newText);
                if (value > 0 && value <= 8) {
                    return change;
                }
            }
            return null;
        }));
        timeoutTextField.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 0,change -> {
            String newText = change.getControlNewText();
            if (newText.isEmpty()) return change;
            if (newText.matches("\\d{0,5}")) {
                return change;
            }
            return null;
        }));
        portTextField.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 443,change -> {
            String newText = change.getControlNewText();
            if (newText.isEmpty()) return change;
            if (newText.matches("\\d{0,4}")) {
                return change;
            }
            return null;
        }));
        scannerAddressTextField.setTextFormatter(new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (!newText.matches("[\\d\\.]*")) {
                return null;
            }
            String[] parts = newText.split("\\.", -1);
            if (parts.length > 4) return null;
            for (String part : parts) {
                if (part.length() > 3) return null;
                if (!part.isEmpty()) {
                    if (Integer.parseInt(part) > 255) return null;
                }
            }
            return change;
        }));
         */
        scannerAddressTextField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            String value = scannerAddressTextField.getText();
            model.setIP(value);
            validationSupport.revalidate();
        });
        scannerUrlTextField.textProperty().addListener((observable, oldValue, newValue) -> {
           model.setURL(newValue);
           validationSupport.revalidate();
        });
        validationSupport.invalidProperty().addListener((observable, oldValue, newValue) -> {
           if (newValue != null) scanButton.setDisable(newValue);
        });
        themeToggleButton.selectedProperty().bindBidirectional(
                homeViewModel.darkModeProperty()
        );
    }

    private void initValueFromSession() {
        themeToggleButton.setSelected(homeViewModel.darkModeProperty().getValue());
    }

}