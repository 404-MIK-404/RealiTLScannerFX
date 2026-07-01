package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAroundTracking;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import com.mik.scanner.reality.tls.fx.session.UserScannerSessionSettings;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
    private final SimpleObjectProperty<UserScanFilter> filter = new SimpleObjectProperty<>();

    @Getter
    private final StringProperty path = new SimpleStringProperty();

    @Getter
    private final StringProperty language = new SimpleStringProperty();

    @Getter
    private final DoubleProperty textSize = new SimpleDoubleProperty();

    @Getter
    private final StringProperty port = new SimpleStringProperty();

    @Getter
    private final StringProperty timeout = new SimpleStringProperty();

    @Getter
    private final StringProperty thread = new SimpleStringProperty();

    @Getter
    private final BooleanProperty verbose = new SimpleBooleanProperty();

    @Getter
    private final StringProperty pathDirectoryOut = new SimpleStringProperty();

    @Getter
    private final StringProperty address = new SimpleStringProperty();

    @Getter
    private final StringProperty ip = new SimpleStringProperty();

    private final SessionService sessionService;

    @PostConstruct
    public void init() {
        loadSettings();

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
        filter.addListener((observable, oldValue, newValue) -> {
            sessionService.addFilter(newValue);
        });

        ip.addListener((observable, oldValue, newValue) -> {
            String ipAddress = newValue.trim();
            sessionService.setIp(ipAddress);
        });
        pathDirectoryOut.addListener((observable, oldValue, newValue) -> {
           sessionService.setPathDirectoryOut(newValue);
        });
        address.addListener((observable, oldValue, newValue) -> {
           sessionService.setUrlAddress(newValue.trim());
        });
        port.addListener((observable, oldValue, newValue) -> {
            Integer port = Integer.parseInt(newValue.trim());
            sessionService.setPort(port);
        });
        thread.addListener((observable, oldValue, newValue) -> {
            Integer thread = Integer.parseInt(newValue.trim());
            sessionService.setCountThread(thread);
        });
        timeout.addListener((observable, oldValue, newValue) -> {
            Integer timeout = Integer.parseInt(newValue.trim());
            sessionService.setTimeout(timeout);
        });
        verbose.addListener((observable, oldValue, newValue) -> {
            sessionService.setVerbose(newValue);
        });

    }

    public List<UserScanFilter> getFilters() {
        return sessionService.getFilters();
    }

    public void addFilter(UserScanFilter filter) {
        sessionService.addFilter(filter);
    }

    public void removeFilter(UserScanFilter filter) {
        sessionService.removeFilter(filter);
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

    public String getPathTool() {
        return sessionService.session.getPathTools();
    }

    public UserScannerSessionSettings getSettingScanUser() {
        return sessionService.session.getSettings();
    }

    private void loadSettings() {
        UserSession session = sessionService.session;
        darkMode.set(session.getDarkMode());
        path.set(session.getPathTools());
        language.set(session.getLanguage());
        textSize.set((double) session.getTextSize());

        ip.set(session.getSettings().getIP());
        port.set(session.getSettings().getPort().toString());
        timeout.set(session.getSettings().getTimeout().toString());
        thread.set(session.getSettings().getThread().toString());
        verbose.set(session.getSettings().isUseVerbose());
        pathDirectoryOut.set(session.getSettings().getPathDirectoryOut());
        address.set(session.getSettings().getURL());

    }

}
