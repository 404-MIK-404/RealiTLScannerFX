package com.mik.scanner.reality.tls.fx.viewmodel;


import com.mik.scanner.reality.tls.fx.events.ChangeTextSizeEvent;
import com.mik.scanner.reality.tls.fx.service.PathService;
import com.mik.scanner.reality.tls.fx.service.SessionService;
import com.mik.scanner.reality.tls.fx.service.SettingService;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class SettingViewModel {

    private final SettingService settingService;

    private final PathService pathService;

    private final ApplicationEventPublisher publisher;

    public DoubleProperty textSizeProperty() {
        return settingService.getTextSize();
    }

    public StringProperty languageProperty() {
        return settingService.getLanguage();
    }

    public StringProperty pathToolProperty() {
        return settingService.getPath();
    }

    public BooleanProperty darkModeProperty() {
        return settingService.getDarkMode();
    }

    public void onEventChangeFontSize(Integer fontSize) {
        publisher.publishEvent(new ChangeTextSizeEvent(this,fontSize));
    }

    public void openLogs() throws IOException {
        pathService.onClickOpenFolderLog();
    }

}
