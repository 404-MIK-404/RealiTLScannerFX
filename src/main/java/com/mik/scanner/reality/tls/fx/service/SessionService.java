package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.session.UserSession;
import com.mik.scanner.reality.tls.fx.store.SessionStore;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionStore store;

    public final UserSession session;

    public void onSaveSession() throws IOException {
        store.saveSession(session);
    }

    public void setDarkMode(boolean darkMode) {
        session.setDarkMode(darkMode);
    }

    public void setTextSize(Integer textSize) {
        session.setTextSize(textSize);
    }

    public void setPathTool(String tool) {
        session.setPathTools(tool);
    }

    public void setLanguage(String language) {
        session.setLanguage(language);
    }
}
