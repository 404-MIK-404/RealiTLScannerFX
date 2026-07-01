package com.mik.scanner.reality.tls.fx.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum View {

    HOME(
            "/views/home-view/home-view.fxml",
            "Home",
            true
    ),

    SETTINGS(
            "/views/setting-view/setting-view.fxml",
            "Settings",
            false
    ),

    ABOUT(
            "/views/about-view/about-view.fxml",
            "About",
            false
    ),

    FILTERS(
            "/views/filters-view/filters-view.fxml",
            "Filters",
            false
    );

    private String fxmlPath;

    private String title;

    private boolean isClosedApplication;


}
