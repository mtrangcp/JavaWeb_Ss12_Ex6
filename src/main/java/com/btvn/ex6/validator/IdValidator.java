package com.btvn.ex6.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IdValidator implements ConstraintValidator<IValidIdPatient, String> {
    @Override
    public boolean isValid(String string, ConstraintValidatorContext constraintValidatorContext) {
        if  (string == null) {
            return true;
        }
        return string.startsWith("BN_");
    }
}
