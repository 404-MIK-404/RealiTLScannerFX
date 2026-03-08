module com.mik.scanner.reality.tls.fx {
    requires javafx.controls;
    requires javafx.fxml;


    /// Spring Boot
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.context;
    requires spring.beans;
    requires spring.core;
    requires spring.aop;
    requires spring.boot.starter.web;
    requires spring.web;
    requires org.apache.tomcat.embed.websocket;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.databind;
    requires java.desktop;
    requires zt.exec;
    requires com.fasterxml.jackson.dataformat.csv;
    requires static lombok;


    opens com.mik.scanner.reality.tls.fx to javafx.fxml, spring.boot, spring.beans, spring.core;

    opens com.mik.scanner.reality.tls.fx.config to javafx.fxml, spring.aop, spring.beans, spring.context, spring.core;

    opens com.mik.scanner.reality.tls.fx.controller to javafx.fxml, spring.context, spring.boot, spring.beans, spring.core;
    //opens com.mik.scanner.reality.tls.fx.service to spring.boot, spring.beans, spring.core;

    opens com.mik.scanner.reality.tls.fx.loader to javafx.fxml, spring.boot, spring.aop, spring.context, spring.beans, spring.core;
    opens com.mik.scanner.reality.tls.fx.model.internal to com.fasterxml.jackson.databind, javafx.fxml, spring.aop, spring.beans, spring.core, spring.boot;

    exports com.mik.scanner.reality.tls.fx;
    exports com.mik.scanner.reality.tls.fx.controller;
    exports com.mik.scanner.reality.tls.fx.util;
    opens com.mik.scanner.reality.tls.fx.util to javafx.fxml, spring.beans, spring.boot, spring.core;
}