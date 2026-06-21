package com.mik.scanner.reality.tls.fx.util;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.nio.file.Path;
import java.util.Optional;

public final class FileChooserUtils {

    public static final FileChooser.ExtensionFilter CSV_FILTER = new FileChooser.ExtensionFilter("CSV file", "*.csv");

    public static final FileChooser.ExtensionFilter JSON_FILTER = new FileChooser.ExtensionFilter("JSON file", "*.json");

    public static final FileChooser.ExtensionFilter EXE_FILTER = new FileChooser.ExtensionFilter("Exe file", "*.exe");

    private FileChooserUtils() {}

    public static Optional<Path> buildFileChooser(final Stage stage, String title, FileChooser.ExtensionFilter ...filters) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(title);
        fileChooser.getExtensionFilters().addAll(filters);
        File selectedFile = fileChooser.showOpenDialog(stage);
        return Optional.ofNullable(selectedFile).map(File::toPath);
    }

    public static Optional<Path> buildSaveFileChooser(final Stage stage, String title,String initFileName,FileChooser.ExtensionFilter ...filters) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(title);
        fileChooser.getExtensionFilters().addAll(filters);
        fileChooser.setInitialFileName(initFileName);
        File selectedFile = fileChooser.showSaveDialog(stage);
        return Optional.ofNullable(selectedFile).map(File::toPath);
    }


}
