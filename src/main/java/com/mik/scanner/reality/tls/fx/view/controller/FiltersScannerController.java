package com.mik.scanner.reality.tls.fx.view.controller;


import com.dlsc.gemsfx.SearchTextField;
import com.mik.scanner.reality.tls.fx.service.I18nService;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import com.mik.scanner.reality.tls.fx.util.AlterUtils;
import com.mik.scanner.reality.tls.fx.view.component.TableViewColumnAction;
import com.mik.scanner.reality.tls.fx.view.component.TableViewDataFilter;
import com.mik.scanner.reality.tls.fx.viewmodel.FiltersScannerViewModel;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.kordamp.ikonli.fontawesome5.FontAwesomeBrands;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class FiltersScannerController implements Initializable {

    @FXML
    private SearchTextField searchTextField;

    @FXML
    private TableView<UserScanFilter> tableViewFilter;

    @FXML
    private TextField domainTextField;

    @FXML
    private Button buttonAddFilter;

    @FXML
    private TableColumn<UserScanFilter, String> actions;

    private final TableViewDataFilter<UserScanFilter> tableViewDataFilter = new TableViewDataFilter<>();

    private final I18nService i18nService;

    private final FiltersScannerViewModel viewModel;


    @FXML
    protected void onClickAddFilter() {
        List<UserScanFilter> filters = tableViewFilter.getItems();
        String domain = domainTextField.getText();
        boolean foundFilter = filters.stream().anyMatch(filter -> filter.getDomain().equalsIgnoreCase(domain));
        if (!foundFilter) {
            UserScanFilter filter = new UserScanFilter();
            filter.setDomain(domain);
            domainTextField.clear();
            this.viewModel.addFilter(filter);
            tableViewFilter.setItems(FXCollections.observableArrayList(viewModel.filters()));
        } else {
            AlterUtils.buildAlter(Alert.AlertType.CONFIRMATION,
                    i18nService.get("alter.exit.title"),
                    i18nService.get("alter.exit.header-text"),
                    i18nService.button("alter.exit.button.name.yes", ButtonBar.ButtonData.YES),
                    i18nService.button("alter.exit.button.name.no", ButtonBar.ButtonData.NO)
            );
        }
    }

    @FXML
    protected void onClickCloseFilterView() {
        Stage stage = (Stage) searchTextField.getScene().getWindow();
        stage.close();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initSearchTextField();
        tableViewFilter.getColumns().stream().filter(col ->
                !col.getId().equalsIgnoreCase("actions")).forEach(column -> {
            TableColumn<UserScanFilter,String> stringColumn = (TableColumn<UserScanFilter, String>) column;
            column.setCellValueFactory(new PropertyValueFactory<>(column.getId()));
            stringColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        });
        searchTextField.textProperty().addListener((observable, oldValue, newValue) -> {
           if (newValue == null) return;
           tableViewDataFilter.onTableFilter(newValue,t -> !t.getDomain().isEmpty());
        });
        tableViewFilter.itemsProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null || newValue.isEmpty()) return;
            tableViewDataFilter.addFilterData(tableViewFilter, newValue);
            tableViewFilter.refresh();
        });
        TableViewColumnAction.onClickDelete.addListener((observable, oldValue, newValue) -> {
            if (newValue == null) return;
            viewModel.removeFilter(newValue);
            tableViewDataFilter.deleteRow(newValue);
        });
        tableViewDataFilter.addFunctionFilter(UserScanFilter::getDomain);
        tableViewFilter.setItems(viewModel.filters());
        actions.setCellFactory(colAction -> new TableViewColumnAction(i18nService));
        onInitValidationForm();
    }

    private void onInitValidationForm() {
        viewModel.setErrorDecoration(false);
        viewModel.addControlRegister(UserScanFilter.class,"domain", domainTextField,false);
        viewModel.getInvalidPropertyValidate().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) return;
            buttonAddFilter.setDisable(newValue);
        });
    }

    private void initSearchTextField() {
        FontIcon icon = FontIcon.of(FontAwesomeSolid.SEARCH, 14);
        icon.setIconColor(Color.WHITE);
        icon.setScaleX(0.7);
        icon.setScaleY(0.7);
        searchTextField.setLeft(icon);
    }
}
