package com.mik.scanner.reality.tls.fx.store;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAfterThrowingTracking;
import com.mik.scanner.reality.tls.fx.config.AppPathConfig;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
@AllArgsConstructor
public class SessionStore {

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final File FILE_SAVE_JSON = new File(AppPathConfig.APP_PATH, "settings.json");

    @LoggingAfterThrowingTracking
    public void saveSession(final UserSession session) throws IOException {
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(FILE_SAVE_JSON,session);
    }

    @LoggingAfterThrowingTracking
    public UserSession loadSession() {
        if (!FILE_SAVE_JSON.getParentFile().exists()) {
            FILE_SAVE_JSON.getParentFile().mkdirs();
        }
        try {
            return onLoadSettingFile();
        } catch (IOException ex) {
            return new UserSession();
        }
    }

    private UserSession onLoadSettingFile() throws IOException {
        UserSession session = null;
        if (FILE_SAVE_JSON.exists() && FILE_SAVE_JSON.length() > 0) {
            session = objectMapper.readValue(FILE_SAVE_JSON, UserSession.class);
            if (session == null) {
                session = new UserSession();
            }
        } else {
            FILE_SAVE_JSON.createNewFile();
            session = new UserSession();
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(FILE_SAVE_JSON, session);
        }
        return session;
    }



}
