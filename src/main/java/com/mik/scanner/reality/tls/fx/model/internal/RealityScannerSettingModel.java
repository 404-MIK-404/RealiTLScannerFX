package com.mik.scanner.reality.tls.fx.model.internal;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RealityScannerSettingModel {


    private boolean isUseVerbose;

    @NotNull(message = "IP должен быть заполнен")
    @Pattern(
            regexp = "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$",
            message = "Некорректный IP"
    )
    private String IP;

    @NotNull(message = "Порт должн быть заполнен")
    private Integer port = 443;

    @Max(65535)
    @NotNull(message = "Timeout пустой !")
    private Integer timeout;

    @Min(value = 1, message = "Должен быть 1 поток")
    @NotNull(message = "Thread пустой !")
    private Integer thread;

    @NotNull(message = "Не должен быть пустым !")
    @URL(message = "Некорректный URL")
    private String URL;

    @NotNull(message = "OUT не пустой")
    private String pathDirectoryOut;
}
