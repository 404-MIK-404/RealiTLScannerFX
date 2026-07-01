package com.mik.scanner.reality.tls.fx.viewmodel;

import com.mik.scanner.reality.tls.fx.service.SettingService;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import com.mik.scanner.reality.tls.fx.validation.BeanValidation;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Control;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class FiltersScannerViewModel {

    private final SettingService settingService;

    private final BeanValidation validation;

    public void addFilter(UserScanFilter filter) {
        settingService.addFilter(filter);
    }

    public void removeFilter(UserScanFilter filter) {
        settingService.removeFilter(filter);
    }

    public ObservableList<UserScanFilter> filters() {
        return FXCollections.observableArrayList(settingService.getFilters());
    }

    public void setErrorDecoration(boolean enabled) {
        validation.setErrorDecoration(enabled);
    }

    public void addControlRegister(Class<?> clazz, String fieldName, Control control, boolean required) {
        validation.addControlRegister(clazz,fieldName,control, required);
    }

    public ReadOnlyBooleanProperty getInvalidPropertyValidate() {
        return validation.getInvalidProperty();
    }


}
