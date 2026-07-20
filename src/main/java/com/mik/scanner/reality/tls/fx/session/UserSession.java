package com.mik.scanner.reality.tls.fx.session;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserSession {

    private String language = null;

    private Integer textSize = 12;

    private String pathTools = "";

    private Boolean darkMode = false;

    private List<UserScanFilter> filters = new ArrayList<>();

    private UserScannerSessionSettings settings = new UserScannerSessionSettings();

}
