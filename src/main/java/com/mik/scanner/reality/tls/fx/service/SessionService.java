package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import com.mik.scanner.reality.tls.fx.store.SessionStore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionStore store;

    public final UserSession session;

    public void onSaveSession() throws IOException {
        store.saveSession(session);
    }

    public List<UserScanFilter> getFilters() {
        return session.getFilters();
    }

    public void addFilter(UserScanFilter filter) {
        session.getFilters().add(filter);
    }

    public void removeFilter(UserScanFilter filter) {
        session.getFilters().remove(filter);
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

    public void setIp(String ip) {
        session.getSettings().setIP(ip);
    }

    public void setPort(Integer port) {
        session.getSettings().setPort(port);
    }

    public void setTimeout(Integer timeout) {
        session.getSettings().setTimeout(timeout);
    }

    public void setCountThread(Integer countThread) {
        session.getSettings().setThread(countThread);
    }

    public void setUrlAddress(String address) {
        session.getSettings().setURL(address);
    }

    public void setPathDirectoryOut(String path) {
        session.getSettings().setPathDirectoryOut(path);
    }

    public void setVerbose(boolean verbose) {
        session.getSettings().setUseVerbose(verbose);
    }

}
