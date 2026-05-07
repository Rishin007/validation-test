package com.example.payload;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StartsWithRISHINValidator implements ConstraintValidator<StartsWithRishin,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        return value!=null && value.startsWith("r");
    }
}
