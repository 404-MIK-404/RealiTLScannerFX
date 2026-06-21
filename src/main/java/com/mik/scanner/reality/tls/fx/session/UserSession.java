package com.mik.scanner.reality.tls.fx.session;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.*;
import lombok.*;

import java.util.Locale;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode
@JsonIgnoreProperties()
public class UserSession {

    private String language = null;

    private Integer textSize = 12;

    private String pathTools = "";

    private Boolean darkMode = false;

    private UserScannerSessionSettings settings = new UserScannerSessionSettings();

}
