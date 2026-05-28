package com.mik.scanner.reality.tls.fx.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum View {

    HOME(
            "/views/home-view/home-view.fxml",
            "Home"
    ),

    SETTINGS(
            "/views/setting-view/setting-view.fxml",
            "Settings"
    ),

    ABOUT(
            "/views/about-view/about-view.fxml",
            "About"
    ),

    FILTERS(
            "/views/filters-view/filters-view.fxml",
            "Filters"
    );

    private String fxmlPath;

    private String title;


}
