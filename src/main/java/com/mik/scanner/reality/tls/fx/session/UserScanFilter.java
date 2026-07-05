package com.mik.scanner.reality.tls.fx.session;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserScanFilter {

    @NotBlank
    @Size(min = 2,max = 255)
    @Pattern(
            regexp = "^(\\*\\.)?[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+|\\.\\*)+$",
            message = "Введите корректное доменное имя или маску"
    )
    private String domain;

}
