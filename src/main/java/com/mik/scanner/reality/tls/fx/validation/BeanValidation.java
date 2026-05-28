package com.mik.scanner.reality.tls.fx.validation;


import com.mik.scanner.reality.tls.fx.annotation.FieldValidation;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import javafx.scene.control.Control;
import org.controlsfx.validation.ValidationResult;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;

import java.util.*;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class BeanValidation<T> {

    private final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();

    private final HashMap<String, FieldValidation> mapControl = new HashMap<>();

    public BeanValidation(Object controller) {
        Class<?> clazz = controller.getClass();
        Arrays.stream(clazz.getDeclaredFields()).filter(field -> field.isAnnotationPresent(FieldValidation.class)).forEach(field -> {
            Class<?> typeField = field.getType();
            if (ClassUtils.isAssignable(Control.class,typeField)) {
                FieldValidation fieldValidation = field.getAnnotation(FieldValidation.class);
                String fieldName = field.getName();
                if (mapControl.containsKey(fieldName)) return;
                mapControl.put(fieldName,fieldValidation);
            }
        });
    }

    public ValidationResult validate(T t, Control control) {
        Set<ConstraintViolation<T>> constraintViolations = validator.validate(t);
        for (ConstraintViolation<T> constraintViolation : constraintViolations) {
            String field = constraintViolation.getPropertyPath().toString();
            String idControl = control.getId();
            if (!mapControl.containsKey(idControl)) {
                control.setStyle("");
                return new ValidationResult();
            }
            FieldValidation fieldValidation = mapControl.get(idControl);
            if (fieldValidation.field().equals(field)) {
                control.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                return ValidationResult.fromError(control,constraintViolation.getMessage());
            }
        }
        control.setStyle("");
        return new ValidationResult();
    }




}
