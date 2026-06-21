package com.mik.scanner.reality.tls.fx.viewmodel;


import com.mik.scanner.reality.tls.fx.service.PathService;
import com.mik.scanner.reality.tls.fx.service.SettingService;
import javafx.beans.property.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class SettingViewModel {

    private final SettingService settingService;

    private final PathService pathService;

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

    public void openLogs() throws IOException {
        pathService.onClickOpenFolderLog();
    }

    public boolean isToolScanner(String path, List<String> keys) throws Exception {
        return settingService.isScannerTool(path, keys);
    }

}
