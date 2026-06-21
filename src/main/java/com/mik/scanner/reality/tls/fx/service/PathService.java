package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAfterThrowingTracking;
import com.mik.scanner.reality.tls.fx.config.AppPathConfig;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
@AllArgsConstructor
public class PathService {

    @LoggingAfterThrowingTracking
    public void onClickOpenFolderLog() throws IOException {
        String os = AppPathConfig.OS_NAME;
        File folder = AppPathConfig.APP_PATH_LOGS;
        if (os.contains("win")) {
            new ProcessBuilder("explorer.exe", folder.getAbsolutePath()).start();
        } else if (os.contains("mac")) {
            new ProcessBuilder("open", folder.getAbsolutePath()).start();
        } else {
            new ProcessBuilder("xdg-open", folder.getAbsolutePath()).start();
        }
    }

}
