package com.mik.scanner.reality.tls.fx.viewmodel;


import com.mik.scanner.reality.tls.fx.model.enums.SearchType;
import com.mik.scanner.reality.tls.fx.model.internal.RealityScannerModel;
import com.mik.scanner.reality.tls.fx.service.CsvService;
import com.mik.scanner.reality.tls.fx.service.FilterService;
import com.mik.scanner.reality.tls.fx.service.ScannerService;
import com.mik.scanner.reality.tls.fx.service.SettingService;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import com.mik.scanner.reality.tls.fx.session.UserScannerSessionSettings;
import com.mik.scanner.reality.tls.fx.validation.BeanValidation;
import javafx.beans.property.*;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import lombok.AllArgsConstructor;
import org.controlsfx.validation.ValidationSupport;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeoutException;

@Component
@AllArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class HomeViewModel {

    private final SettingService settingService;

    private final ScannerService scannerService;

    private final CsvService csvService;

    private final FilterService filterService;

    private final BeanValidation validation;

    public BooleanProperty darkModeProperty() {
        return settingService.getDarkMode();
    }

    public StringProperty ipAddressProperty() {
        return settingService.getIp();
    }

    public BooleanProperty verboseModeProperty() {
        return settingService.getVerbose();
    }

    public StringProperty pathDirectoryOut() {
        return settingService.getPathDirectoryOut();
    }

    public StringProperty portProperty() {
        return settingService.getPort();
    }

    public SimpleObjectProperty<SearchType> searchTypeProperty() {
        return settingService.getSearchType();
    }

    public StringProperty countThreadProperty() {
        return settingService.getThread();
    }

    public StringProperty timeoutProperty() {
        return settingService.getTimeout();
    }

    public StringProperty pathToolProperty() {
        return settingService.getPath();
    }

    public void setErrorDecoration(boolean enabled) {
        validation.setErrorDecoration(enabled);
    }

    public void addControlRegister(Class<?> clazz,String fieldName,Control control,boolean required) {
        validation.addControlRegister(clazz,fieldName,control, required);
    }

    public void addControlRegisterBySearchType(Class<?> clazz,String fieldName,Control control,boolean required) {
        SimpleObjectProperty<SearchType> searchType = settingService.getSearchType();
        validation.addControlRegister(clazz,fieldName,control, required, searchType);
    }

    public ReadOnlyBooleanProperty getInvalidPropertyValidate() {
        return validation.getInvalidProperty();
    }

    public void revalidateForm() {
        validation.revalidate();
    }

    public SimpleObjectProperty<RealityScannerModel> getScanResultProperty() {
        return csvService.getResultScanner();
    }

    public void stopScanIpAddress() {
        scannerService.stopScan();
    }

    public void scanIpAddress() throws IllegalAccessException, IOException, InterruptedException, TimeoutException {
        UserScannerSessionSettings userScannerSessionSettings = settingService.getSettingScanUser();
        String pathTool = settingService.getPathTool();
        SearchType type = settingService.getSearchType().get();
        scannerService.scanIpAddress(pathTool,userScannerSessionSettings,type);
    }

    public void fileExportToCsv(Path path, List<RealityScannerModel> items) {
        try {
            csvService.writeCsvToFile(path,items);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean filterValue(RealityScannerModel value) {
        List<UserScanFilter> filters = settingService.getFilters();
        return !filterService.onFilterScan(filters,value);
    }

}
