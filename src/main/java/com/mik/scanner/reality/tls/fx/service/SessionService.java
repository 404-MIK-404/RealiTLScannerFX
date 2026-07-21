package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.model.enums.SearchType;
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

    public void setPort(String port) {
        session.getSettings().setPort(port);
    }

    public void setSearchType(SearchType type) {
        session.getSettings().setSearch_by(type);
    }

    public void setTimeout(String timeout) {
        session.getSettings().setTimeout(timeout);
    }

    public void setCountThread(String countThread) {
        session.getSettings().setThread(countThread);
    }

    public void setPathDirectoryOut(String path) {
        session.getSettings().setPathDirectoryOut(path);
    }

    public void setVerbose(boolean verbose) {
        session.getSettings().setUseVerbose(verbose);
    }

}
