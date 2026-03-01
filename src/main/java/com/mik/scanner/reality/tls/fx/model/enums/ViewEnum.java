package com.mik.scanner.reality.tls.fx.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ViewEnum {


    HOME("/hello-view.fxml","Hello");

    private String fxmlView;

    private String title;

}
