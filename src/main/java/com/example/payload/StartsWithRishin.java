package com.example.payload;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;


@Documented
@Constraint(validatedBy=StartsWithRISHINValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface StartsWithRishin {
    String message() default "FIRSTNAME MUST START WITH 'RISHIN'!!!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}