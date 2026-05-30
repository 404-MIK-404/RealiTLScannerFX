package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAroundTracking;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.util.List;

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
        UserSession session = sessionService.session;
        darkMode.set(session.getDarkMode());
        path.set(session.getPathTools());
        language.set(session.getLanguage());
        textSize.set((double) session.getTextSize());
        darkMode.addListener((observable, oldValue, newValue) -> {
            sessionService.setDarkMode(newValue);
        });
        path.addListener((observable, oldValue, newValue) -> {
            sessionService.setPathTool(newValue);
        });
        language.addListener((observable, oldValue, newValue) -> {
            sessionService.setLanguage(newValue);
        });
        textSize.addListener((observable, oldValue, newValue) -> {
            sessionService.setTextSize(newValue.intValue());
        });
    }



    @LoggingAroundTracking
    public boolean isScannerTool(String path, List<String> keys) throws Exception {
        try (FileChannel fc = FileChannel.open(Path.of(path))) {
            ByteBuffer buffer = fc.map(FileChannel.MapMode.READ_ONLY, 0, fc.size());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < buffer.limit(); i++) {
                byte b = buffer.get(i);
                if (b >= 32 && b <= 126) {
                    sb.append((char) b);
                } else {
                    if (sb.length() >= 4) {
                        String chunk = sb.toString();
                        for (String key : keys) {
                            if (chunk.contains(key)) {
                                return true;
                            }
                        }
                    }
                    sb.setLength(0);
                }
            }
            if (sb.length() >= 4) {
                String chunk = sb.toString();
                for (String key : keys) {
                    if (chunk.contains(key)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

}
