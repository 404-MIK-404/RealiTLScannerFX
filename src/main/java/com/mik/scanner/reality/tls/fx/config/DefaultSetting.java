package com.mik.scanner.reality.tls.fx.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "app.setting")
public class DefaultSetting {


    private List<String> languages;

    private String toolScannerPath;

}
