package com.mik.scanner.reality.tls.fx.view.controller;


import com.jfoenix.controls.JFXToggleButton;
import com.mik.scanner.reality.tls.fx.loader.SpringFxLoader;
import com.mik.scanner.reality.tls.fx.model.enums.SearchType;
import com.mik.scanner.reality.tls.fx.model.enums.View;
import com.mik.scanner.reality.tls.fx.model.internal.RealityScannerModel;
import com.mik.scanner.reality.tls.fx.service.I18nService;
import com.mik.scanner.reality.tls.fx.session.UserScannerSessionSettings;
import com.mik.scanner.reality.tls.fx.util.AlterUtils;
import com.mik.scanner.reality.tls.fx.util.FileChooserUtils;
import com.mik.scanner.reality.tls.fx.util.TextFormatterUtils;
import com.mik.scanner.reality.tls.fx.viewmodel.HomeViewModel;
import javafx.application.HostServices;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class HomeController implements Initializable {

    private final HostServices hostServices;

    private final I18nService i18nService;

    @FXML
    private TableView<RealityScannerModel> tableViewScanner;

    @FXML
    private Label labelNotFindTool;

    @FXML
    private CheckBox settingVerboseCheckBox;

    @FXML
    private TextField scannerAddressTextField;

    @FXML
    private Label portLabel;

    @FXML
    private TextField portTextField;

    @FXML
    private Label timeoutLabel;

    @FXML
    private TextField timeoutTextField;

    @FXML
    private Label countThreadLabel;

    @FXML
    private TextField countThreadTextField;

    @FXML
    private ToolBar toolbarMenu;

    @FXML
    private TextField outputDirectoryPathTextField;

    @FXML
    private VBox enterPanelVBox;

    @FXML
    private Button scanButton;

    @FXML
    private Button stopScanButton;

    @FXML
    private Button exportToCsvButton;

    @FXML
    private JFXToggleButton themeToggleButton;

    @FXML
    private HBox toolbarHBox;

    @FXML
    private MenuButton searchTypeButton;

    private final SpringFxLoader loader;

    private final HomeViewModel homeViewModel;

    private Thread threadScanIp;

    @FXML
    protected void onClickActionGitHubRepositoryScanner() {
        hostServices.showDocument(
                "https://github.com/XTLS/RealiTLScanner"
        );
    }

    @FXML
    protected void onClickActionGitHubMyRepositoryGUI() {
        hostServices.showDocument(
                "https://github.com/404-MIK-404/RealiTLScannerFX"
        );
    }

    @FXML
    protected void onClickActionResetPort() {

        Optional<ButtonType> result = AlterUtils.buildAlter(Alert.AlertType.WARNING,
                i18nService.get("alter.exit.title"),
                i18nService.get("alter.reset-port"),
                i18nService.button("alter.exit.button.name.yes",ButtonBar.ButtonData.YES),
                i18nService.button("alter.exit.button.name.no", ButtonBar.ButtonData.NO)
        );
        result.ifPresent(resultRes -> {
            if (resultRes.getButtonData() != ButtonBar.ButtonData.YES) return;
            this.portTextField.setText("443");
            homeViewModel.revalidateForm();
        });

    }

    @FXML
    protected void onClickPathDirectoryOutFile() {
        Stage stage = (Stage) outputDirectoryPathTextField.getScene().getWindow();
        FileChooserUtils.buildSaveFileChooser(stage, i18nService.get("chooser.output-directory.title"), "out.csv", FileChooserUtils.CSV_FILTER).ifPresent(path-> {
            outputDirectoryPathTextField.setText(path.toString());
        });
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

        Task<Void> scanTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                homeViewModel.scanIpAddress();
                return null;
            }
        };

        scanTask.setOnSucceeded(e -> {
            scanButton.setDisable(true);
            stopScanButton.setDisable(false);
            enterPanelVBox.setDisable(true);
            toolbarHBox.setDisable(true);
            toolbarMenu.setDisable(true);
        });

        scanTask.setOnFailed(e -> {
            scanButton.setDisable(false);
            stopScanButton.setDisable(true);
            enterPanelVBox.setDisable(false);
            toolbarHBox.setDisable(false);
            toolbarMenu.setDisable(false);
        });

        threadScanIp = new Thread(scanTask);
        scanButton.setDisable(true);
        stopScanButton.setDisable(false);
        enterPanelVBox.setDisable(true);
        toolbarHBox.setDisable(true);
        toolbarMenu.setDisable(true);
        threadScanIp.start();
    }

    @FXML
    protected void onClickStopScanButton() {
        threadScanIp.interrupt();
        homeViewModel.stopScanIpAddress();
        scanButton.setDisable(false);
        stopScanButton.setDisable(true);
        enterPanelVBox.setDisable(false);
        toolbarHBox.setDisable(false);
        toolbarMenu.setDisable(false);
        exportToCsvButton.setDisable(tableViewScanner.getItems().isEmpty());
    }


    @FXML
    protected void onClickExportToCsvButton() {
        Stage stage = (Stage) exportToCsvButton.getScene().getWindow();
        FileChooserUtils.buildSaveFileChooser(stage, i18nService.get("chooser.file.export.title"), "out.csv", FileChooserUtils.CSV_FILTER).ifPresent(path-> {
            homeViewModel.fileExportToCsv(path, tableViewScanner.getItems());
            AlterUtils.buildAlter(Alert.AlertType.CONFIRMATION,
                    i18nService.get("alter.export.title"),
                    i18nService.get("alter.export.message"),
                    i18nService.get("alter.export.warning", path.toString(),
                            ButtonType.OK)
            );
        });
    }

    @FXML
    protected void onClickCloseApplication() {
        Optional<ButtonType> result = AlterUtils.buildAlter(Alert.AlertType.CONFIRMATION,
                i18nService.get("alter.exit.title"),
                i18nService.get("alter.exit.header-text"),
                i18nService.button("alter.exit.button.name.yes",ButtonBar.ButtonData.YES),
                i18nService.button("alter.exit.button.name.no", ButtonBar.ButtonData.NO)
        );
        result.ifPresent(resultRes -> {
            if (resultRes.getButtonData() != ButtonBar.ButtonData.YES) return;
            Platform.exit();
        });
    }

    @FXML
    protected void onChangeSearchByIp() {
        SearchType searchType = homeViewModel.searchTypeProperty().getValue();
        if (searchType == SearchType.IP) return;
        homeViewModel.searchTypeProperty().set(SearchType.IP);
        homeViewModel.ipAddressProperty().set("");
        scannerAddressTextField.setTextFormatter(
                TextFormatterUtils.scannerAddressTextFormatter()
        );
    }

    @FXML
    protected void onChangeSearchByDomain() {
        SearchType searchType = homeViewModel.searchTypeProperty().getValue();
        if (searchType == SearchType.DOMAIN) return;
        homeViewModel.searchTypeProperty().set(SearchType.DOMAIN);
        homeViewModel.ipAddressProperty().set("");
        scannerAddressTextField.setTextFormatter(null);
    }

    @FXML
    protected void onChangeSearchByUrl() {
        SearchType searchType = homeViewModel.searchTypeProperty().getValue();
        if (searchType == SearchType.URL) return;
        homeViewModel.searchTypeProperty().set(SearchType.URL);
        homeViewModel.ipAddressProperty().set("");
        scannerAddressTextField.setTextFormatter(null);
    }

    @FXML
    protected void onClickCopyFromCell(KeyEvent keyEvent) {
        if (!(keyEvent.isControlDown() && keyEvent.getCode() == KeyCode.C)) return;
        TablePosition pos = tableViewScanner.getFocusModel().getFocusedCell();
        if (pos == null) return;
        Object cellValue = pos.getTableColumn().getCellData(pos.getRow());
        if (cellValue == null) return;
        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();
        content.putString(cellValue.toString());
        clipboard.setContent(content);
        keyEvent.consume();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        exportToCsvButton.setDisable(tableViewScanner.getItems().isEmpty());
        tableViewScanner.getColumns().forEach(column -> {
            TableColumn<RealityScannerModel,String> stringColumn = (TableColumn<RealityScannerModel, String>) column;
            column.setCellValueFactory(new PropertyValueFactory<>(column.getId()));
            stringColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        });
        homeViewModel.getScanResultProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) return;
            boolean isValidValue = this.homeViewModel.filterValue(newValue);
            if (isValidValue) tableViewScanner.getItems().add(newValue);
        });

        bindWidthToLabel(portLabel,portTextField);
        bindWidthToLabel(timeoutLabel,timeoutTextField);
        bindWidthToLabel(countThreadLabel,countThreadTextField);
        onValidationForm();
        initValueFromSession();
        onEventOnChangeCheckBox();
    }


    private void onEventOnChangeCheckBox() {
        homeViewModel.getInvalidPropertyValidate().addListener((observable, oldValue, newValue) -> {
            String pathTool = homeViewModel.pathToolProperty().getValue();
            if (newValue != null) scanButton.setDisable(newValue);
            if (Objects.isNull(pathTool) || pathTool.isEmpty()) scanButton.setDisable(true);
        });
        homeViewModel.pathToolProperty().addListener((observable, oldValue, newValue) -> {
            updateLabelToolIsNotFound(newValue);
        });
        homeViewModel.searchTypeProperty().addListener((observable, oldValue, newValue) -> {
            updateSearchType(newValue);
        });
        searchTypeButton.textProperty().bind(
                Bindings.createStringBinding(
                        () -> i18nService.get(
                                "home.menu-button.search",
                                homeViewModel.searchTypeProperty().get().name()
                        ),
                        i18nService.getObjectPropertyResourceBundle(),
                        homeViewModel.searchTypeProperty()
                )
        );

        onTextFormatter();
        scannerAddressTextField.textProperty().bindBidirectional(
                homeViewModel.ipAddressProperty()
        );
        portTextField.textProperty().bindBidirectional(
                homeViewModel.portProperty()
        );
        timeoutTextField.textProperty().bindBidirectional(
                homeViewModel.timeoutProperty()
        );
        countThreadTextField.textProperty().bindBidirectional(
                homeViewModel.countThreadProperty()
        );
        outputDirectoryPathTextField.textProperty().bindBidirectional(
                homeViewModel.pathDirectoryOut()
        );
        settingVerboseCheckBox.selectedProperty().bindBidirectional(
                homeViewModel.verboseModeProperty()
        );
        themeToggleButton.selectedProperty().bindBidirectional(
                homeViewModel.darkModeProperty()
        );
    }

    private void onValidationForm() {
        homeViewModel.setErrorDecoration(false);
        homeViewModel.addControlRegisterBySearchType(UserScannerSessionSettings.class,
                "IP", scannerAddressTextField,false);
        homeViewModel.addControlRegister(UserScannerSessionSettings.class,
                "port", portTextField, false);
        homeViewModel.addControlRegister(UserScannerSessionSettings.class,
                "timeout", timeoutTextField,false);
        homeViewModel.addControlRegister(UserScannerSessionSettings.class,
                "thread",countThreadTextField,false);
    }

    private void onTextFormatter() {
        countThreadTextField.setTextFormatter(
                TextFormatterUtils.integerRangeFormatter(1, 1, 8)
        );
        timeoutTextField.setTextFormatter(
                TextFormatterUtils.integerRangeFormatter(30, 0, 99999)
        );
        portTextField.setTextFormatter(
                TextFormatterUtils.integerRangeFormatter(443, 1, 9999)
        );
    }

    private void bindWidthToLabel(Label label, TextField textField) {
        Runnable updateWidth = () -> {
            double labelWidth = computeTextWidth(label.getFont(), label.getText());
            textField.setPrefWidth(labelWidth + 60);
            textField.setMaxWidth(labelWidth + 60);
        };

        label.textProperty().addListener((obs, old, val) -> updateWidth.run());
        label.fontProperty().addListener((obs, old, val) -> updateWidth.run());
        updateWidth.run();
    }

    private double computeTextWidth(Font font, String text) {
        Text helper = new Text(text);
        helper.setFont(font);
        return helper.getLayoutBounds().getWidth();
    }

    private void initValueFromSession() {
        themeToggleButton.setSelected(homeViewModel.darkModeProperty().getValue());
        updateSearchType(homeViewModel.searchTypeProperty().getValue());
        updateLabelToolIsNotFound(homeViewModel.pathToolProperty().getValue());
    }

    private void updateLabelToolIsNotFound(String pathTool) {
        labelNotFindTool.setVisible(false);
        if (Objects.isNull(pathTool) || pathTool.isEmpty()) {
            labelNotFindTool.setVisible(true);
        }
    }

    private void updateSearchType(SearchType type) {
        if (type == null) return;
        if (type == SearchType.IP) {
            scannerAddressTextField.setTextFormatter(
                    TextFormatterUtils.scannerAddressTextFormatter()
            );
        } else {
            scannerAddressTextField.setTextFormatter(null);
        }
    }

}