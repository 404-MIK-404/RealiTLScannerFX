package com.mik.scanner.reality.tls.fx.viewmodel;


import com.mik.scanner.reality.tls.fx.service.SettingService;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class HomeViewModel {

    private final SettingService settingService;


    public BooleanProperty darkModeProperty() {
        return settingService.getDarkMode();
    }

}
