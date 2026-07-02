package com.mik.scanner.reality.tls.fx.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum View {

    HOME(
            "/views/home-view/home-view.fxml",
            "home.title",
            true,
            "ip-location.png"
    ),

    SETTINGS(
            "/views/setting-view/setting-view.fxml",
            "settings.title",
            false,
            "settings.png"
    ),

    FILTERS(
            "/views/filters-view/filters-view.fxml",
            "filter.title",
            false,
            "filter-check.png"
    );

    private String fxmlPath;

    private String title;

    private boolean isClosedApplication;

    private String pathIcon;

}
