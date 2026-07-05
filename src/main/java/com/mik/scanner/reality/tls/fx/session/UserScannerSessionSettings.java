package com.mik.scanner.reality.tls.fx.session;


import com.mik.scanner.reality.tls.fx.annotation.ScannerValidation;
import com.mik.scanner.reality.tls.fx.config.AppPathConfig;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserScannerSessionSettings {

    @ScannerValidation(command = "-v")
    private boolean isUseVerbose = false;

    @NotNull(message = "IP должен быть заполнен")
    @Pattern(
            regexp = "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$",
            message = "Некорректный IP"
    )
    @ScannerValidation(command = "-addr", isNeedSetValue = true)
    private String IP = "";

    @NotNull(message = "Порт должн быть заполнен")
    @NotEmpty()
    @ScannerValidation(command = "-port", isNeedSetValue = true)
    private String port = "443";

    @Max(65535)
    @NotNull(message = "Timeout пустой !")
    @ScannerValidation(command = "-timeout", isNeedSetValue = true)
    private String timeout = "10";

    @Min(value = 1, message = "Должен быть 1 поток")
    @NotNull(message = "Thread пустой !")
    @ScannerValidation(command = "-thread", isNeedSetValue = true)
    private String thread = "1";

    @NotNull(message = "Не должен быть пустым !")
    @NotBlank(message = "URL не должен быть пустым !")
    @URL(message = "Некорректный URL")
    @ScannerValidation(command = "-url" , isNeedSetValue = true)
    private String URL = "";

    @NotNull(message = "OUT не пустой")
    @NotBlank(message = "OUT не должен быть пустым")
    @ScannerValidation(command = "-out" , isNeedSetValue = true)
    private String pathDirectoryOut = "";

    public static class UserScannerSessionSettingsBuilder {

        private static boolean isHaveOutputParam = false;

        private static Path path;

        public static Map<String,String> build(UserScannerSessionSettings settings) throws IllegalAccessException, IOException {
            isHaveOutputParam = false;
            Map<String,String> map = new HashMap<>();
            if (settings == null) return map;

            Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

            Class<?> clazz = settings.getClass();
            Field[] fields = clazz.getDeclaredFields();

            for (Field f : fields) {
                Annotation[] annotations = f.getAnnotations();
                for (Annotation a : annotations) {
                    if (a instanceof ScannerValidation scannerValidation) {
                        boolean isNeedSetValue = scannerValidation.isNeedSetValue();
                        f.setAccessible(true);
                        Object value = f.get(settings);
                        Set<? extends ConstraintViolation<?>> constraintViolations = validator.validateValue(clazz, f.getName(),value);
                        boolean isViolationEmpty = constraintViolations.isEmpty();
                        if (!isNeedSetValue) {
                            if (isViolationEmpty) map.put(scannerValidation.command(), "");
                        } else {
                            if (isViolationEmpty) {
                                if (f.getName().equalsIgnoreCase("pathDirectoryOut")) isHaveOutputParam = true;
                                map.put(scannerValidation.command(),value.toString());
                            }
                        }
                        f.setAccessible(false);
                    }
                }
            }
            if (!isHaveOutputParam) {
                path = Files.createTempFile("out",".csv");
                map.put("-out",path.toString());
            }
            return map;
        }

        public static void removeTempFile() throws IOException {
            if (!isHaveOutputParam) {
                Files.deleteIfExists(path);
            }
        }

    }


}
