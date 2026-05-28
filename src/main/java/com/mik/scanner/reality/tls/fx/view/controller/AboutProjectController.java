package com.mik.scanner.reality.tls.fx.view.controller;


import javafx.fxml.Initializable;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class AboutProjectController implements Initializable {





    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

}
