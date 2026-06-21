package com.mik.scanner.reality.tls.fx.validation;


import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.scene.control.Control;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.controlsfx.validation.ValidationResult;
import org.controlsfx.validation.ValidationSupport;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class BeanValidation {

    private final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();

    @Getter
    private final ValidationSupport validation = new ValidationSupport();

    public ValidationResult validate(Class<?> clazz,String fieldName,Control control, Object value) {
        Set<? extends ConstraintViolation<?>> constraintViolations = validator.validateValue(clazz, fieldName, value);
        control.setStyle("");
        if (constraintViolations.isEmpty()) return new ValidationResult();
        control.setStyle("-fx-border-color: red;");
        String message = constraintViolations.stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));
        return ValidationResult.fromError(control,message);
    }

    public void setErrorDecoration(boolean enabled) {
        validation.setErrorDecorationEnabled(enabled);
    }

    public void addControlRegister(Class<?> clazz,String fieldName,Control element, boolean required) {
        validation.registerValidator(element, required, ((control, object) ->
                validate(clazz,fieldName,control,object)
        ));
    }

    public ReadOnlyBooleanProperty getInvalidProperty() {
        return this.validation.invalidProperty();
    }

    public void revalidate() {
        this.validation.revalidate();
    }


}
