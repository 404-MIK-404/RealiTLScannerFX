package com.mik.scanner.reality.tls.fx.util;


import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Optional;

public final class DirectoryChooserUtils {

    private DirectoryChooserUtils() {}

    public static Optional<String> buildDirectoryChooser(final Stage stage, String title) {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle(title);
        directoryChooser.setInitialDirectory(
                new File(System.getProperty("user.home"))
        );
        File selectedDirectory = directoryChooser.showDialog(stage);
        return Optional.ofNullable(selectedDirectory).map(File::getAbsolutePath);
    }

}
