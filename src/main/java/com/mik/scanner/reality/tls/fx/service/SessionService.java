package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.session.UserSession;
import com.mik.scanner.reality.tls.fx.store.SessionStore;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SessionService {

    private final SessionStore store;

    @Getter
    private final UserSession session;

    public SessionService(SessionStore store) throws IOException {
        this.store = store;
        this.session = store.loadSession();
    }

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

    public boolean getDarkMode() {
        return session.getDarkMode();
    }

    public Integer getTextSize() {
        return session.getTextSize();
    }

    public String getPathTool() {
        return session.getPathTools();
    }

    public String getLanguage() {
        return session.getLanguage();
    }


}
