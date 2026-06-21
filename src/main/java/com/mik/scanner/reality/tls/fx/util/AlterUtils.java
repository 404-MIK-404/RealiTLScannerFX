package com.mik.scanner.reality.tls.fx.util;


import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public final class AlterUtils {

    private AlterUtils() {}


    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        return alert.showAndWait();
    }

    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title, String header, ButtonType... buttons) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.getButtonTypes().setAll(buttons);
        return alert.showAndWait();
    }


    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title, String header) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        return alert.showAndWait();
    }

    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        return alert.showAndWait();
    }

}
