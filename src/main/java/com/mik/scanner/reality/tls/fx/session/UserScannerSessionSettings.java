package com.mik.scanner.reality.tls.fx.session;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mik.scanner.reality.tls.fx.annotation.ScannerValidation;
import com.mik.scanner.reality.tls.fx.annotation.ScannerValidationItem;
import com.mik.scanner.reality.tls.fx.annotation.ScannerValidationList;
import com.mik.scanner.reality.tls.fx.config.AppPathConfig;
import com.mik.scanner.reality.tls.fx.groups.DomainGroup;
import com.mik.scanner.reality.tls.fx.groups.IpGroup;
import com.mik.scanner.reality.tls.fx.groups.UrlGroup;
import com.mik.scanner.reality.tls.fx.model.enums.SearchType;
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserScannerSessionSettings {

    @ScannerValidation(command = "-v")
    private boolean isUseVerbose = false;

    @NotNull(message = "IP должен быть заполнен")
    @Pattern.List({
            @Pattern(
                    regexp = "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$",
                    message = "Некорректный IP",
                    groups = IpGroup.class
            ),
            @Pattern(
                    regexp = "^(?=.{1,253}$)(?!-)(?:[a-zA-Z0-9-]{1,63}\\.)+[a-zA-Z]{2,63}$",
                    message = "Некорректный домен",
                    groups = DomainGroup.class
            ),
            @Pattern(
                    regexp = "^(https?://)([\\w-]+\\.)+[\\w-]{2,63}(:\\d{1,5})?(/\\S*)?$",
                    message = "Некорректный URL",
                    groups = UrlGroup.class
            )
    })
    @ScannerValidationList.List(items = {
            @ScannerValidationItem(
                    type = SearchType.IP,
                    command = "-addr",
                    isNeedSetValue = true
            ),
            @ScannerValidationItem(
                    type = SearchType.DOMAIN,
                    command = "-addr",
                    isNeedSetValue = true
            ),
            @ScannerValidationItem(
                    type = SearchType.URL,
                    command = "-url",
                    isNeedSetValue = true
            ),
    })
    private String IP = "";

    private SearchType search_by = SearchType.IP;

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

    @NotNull(message = "OUT не пустой")
    @NotBlank(message = "OUT не должен быть пустым")
    @ScannerValidation(command = "-out" , isNeedSetValue = true)
    private String pathDirectoryOut = "";

    public static class UserScannerSessionSettingsBuilder {

        private static boolean isHaveOutputParam = false;

        private static Path path;

        public static Map<String,String> build(UserScannerSessionSettings settings, SearchType type) throws IllegalAccessException, IOException {
            isHaveOutputParam = false;
            Map<String,String> map = new HashMap<>();
            if (settings == null) return map;

            //Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

            Class<?> clazz = settings.getClass();
            Field[] fields = clazz.getDeclaredFields();

            for (Field f : fields) {
                Annotation[] annotations = f.getAnnotations();
                for (Annotation a : annotations) {
                    annotationScannerValidation(a,f,settings,map,clazz);
                    annotationScannerValidationList(a,f,settings,map,clazz,type);
                    /*
                    if (a instanceof ScannerValidation scannerValidation) {
                        boolean isNeedSetValue = scannerValidation.isNeedSetValue();
                        f.setAccessible(true);
                        Object value = f.get(settings);
                        boolean isValidationCorrect = isValidationEmpty(validator,clazz,f,value);
                        onLoadData(map,value,scannerValidation.command(),f, isValidationCorrect, isNeedSetValue);
                        f.setAccessible(false);
                    }
                    if (a instanceof ScannerValidationList.List scannerValidationList) {
                        Optional<ScannerValidationItem> item = Arrays.stream(scannerValidationList.items()).filter(it -> it.type() == type).findFirst();
                        if (item.isEmpty()) continue;
                        ScannerValidationItem scannerValidation = item.get();
                        boolean isNeedSetValue = scannerValidation.isNeedSetValue();
                        Class<?> group = switch (type) {
                            case IP -> IpGroup.class;
                            case DOMAIN -> DomainGroup.class;
                            case URL -> UrlGroup.class;
                        };
                        f.setAccessible(true);
                        Object value = f.get(settings);
                        boolean isValidationCorrect = isValidationEmpty(validator,clazz,f,value, group);
                        onLoadData(map,value,scannerValidation.command(),f,  isValidationCorrect, isNeedSetValue);
                        f.setAccessible(false);
                    }

                     */
                }
            }
            if (!isHaveOutputParam) {
                path = Files.createTempFile("out",".csv");
                map.put("-out",path.toString());
            }
            return map;
        }

        private static void annotationScannerValidation(Annotation a, Field f,UserScannerSessionSettings settings, Map<String,String> map, Class<?> clazz) throws IllegalAccessException {
            if (a instanceof ScannerValidation scannerValidation) {
                Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
                boolean isNeedSetValue = scannerValidation.isNeedSetValue();
                f.setAccessible(true);
                Object value = f.get(settings);
                boolean isValidationCorrect = isValidationEmpty(validator,clazz,f,value);
                onLoadData(map,value,scannerValidation.command(),f, isValidationCorrect, isNeedSetValue);
                f.setAccessible(false);
            }
        }

        private static void annotationScannerValidationList(Annotation a, Field f, UserScannerSessionSettings settings, Map<String,String> map, Class<?> clazz, SearchType type) throws IllegalAccessException  {
            if (a instanceof ScannerValidationList.List scannerValidationList) {
                Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
                Optional<ScannerValidationItem> item = Arrays.stream(scannerValidationList.items()).filter(it -> it.type() == type).findFirst();
                if (item.isEmpty()) return;
                ScannerValidationItem scannerValidation = item.get();
                boolean isNeedSetValue = scannerValidation.isNeedSetValue();
                Class<?> group = switch (type) {
                    case IP -> IpGroup.class;
                    case DOMAIN -> DomainGroup.class;
                    case URL -> UrlGroup.class;
                };
                f.setAccessible(true);
                Object value = f.get(settings);
                boolean isValidationCorrect = isValidationEmpty(validator,clazz,f,value, group);
                onLoadData(map,value,scannerValidation.command(),f,  isValidationCorrect, isNeedSetValue);
                f.setAccessible(false);
            }
        }

        private static void onLoadData(Map<String,String> map,Object value,String command,Field f,boolean isViolationEmpty, boolean isNeedSetValue) {
            if (!isNeedSetValue) {
                if (isViolationEmpty) map.put(command, "");
            } else {
                if (isViolationEmpty) {
                    if (f.getName().equalsIgnoreCase("pathDirectoryOut")) isHaveOutputParam = true;
                    map.put(command,value.toString());
                }
            }
        }

        private static boolean isValidationEmpty(Validator validator, Class<?> clazz,Field f, Object value) {
            Set<? extends ConstraintViolation<?>> constraintViolations = validator.validateValue(clazz, f.getName(),value);
            return constraintViolations.isEmpty();
        }

        private static boolean isValidationEmpty(Validator validator, Class<?> clazz,Field f, Object value, Class<?> ...groups) {
            Set<? extends ConstraintViolation<?>> constraintViolations = validator.validateValue(clazz, f.getName(),value, groups);
            return constraintViolations.isEmpty();
        }

        public static void removeTempFile() throws IOException {
            if (!isHaveOutputParam) {
                Files.deleteIfExists(path);
            }
        }

    }


}
