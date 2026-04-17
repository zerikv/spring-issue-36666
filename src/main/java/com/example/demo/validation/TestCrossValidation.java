package com.example.demo.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Method-level constraint that delegates cross-parameter validation to {@link TestCrossValidator}.
 * Must be placed on a method; validation targets the full parameter array.
 */
@Documented
@Constraint(validatedBy = TestCrossValidator.class)
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TestCrossValidation {

    String message() default "Cross-parameter validation failed";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
