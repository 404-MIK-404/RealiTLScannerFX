package com.mik.scanner.reality.tls.fx.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum View {


    HOME("/hello-view.fxml","Hello", "hello-view.css");

    private String fxmlPath;

    private String title;

    private String cssPath;

}
