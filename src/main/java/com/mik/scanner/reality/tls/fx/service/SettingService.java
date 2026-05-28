package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.session.UserSession;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class SettingService {

    @Getter
    private final BooleanProperty darkMode = new SimpleBooleanProperty(false);

    @Getter
    private final StringProperty path = new SimpleStringProperty();

    @Getter
    private final StringProperty language = new SimpleStringProperty();

    @Getter
    private final DoubleProperty textSize = new SimpleDoubleProperty();

    private final SessionService sessionService;

    @PostConstruct
    public void init() {
        UserSession session = sessionService.getSession();
        darkMode.set(session.getDarkMode());
        path.set(session.getPathTools());
        language.set(session.getLanguage());
        textSize.set((double) session.getTextSize());
        darkMode.addListener((observable, oldValue, newValue) -> {
            sessionService.setDarkMode(newValue);
            System.out.println("darkMode  FROM SETTING SERVICE " + newValue);
        });
        path.addListener((observable, oldValue, newValue) -> {
            sessionService.setPathTool(newValue);
            System.out.println("path  FROM SETTING SERVICE" + newValue);
        });
        language.addListener((observable, oldValue, newValue) -> {
            sessionService.setLanguage(newValue);
            System.out.println("language  FROM SETTING SERVICE " + newValue);
        });
        textSize.addListener((observable, oldValue, newValue) -> {
            sessionService.setTextSize(newValue.intValue());
            System.out.println("textSize FROM SETTING SERVICE " + newValue.intValue());
        });
    }

}
