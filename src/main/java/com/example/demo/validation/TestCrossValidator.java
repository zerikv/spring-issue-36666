package com.example.demo.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.constraintvalidation.SupportedValidationTarget;
import jakarta.validation.constraintvalidation.ValidationTarget;

/**
 * Cross-parameter validator for {@link TestCrossValidation}.
 *
 * Targets the full parameter array of the annotated method.
 * Always returns {@code false} to unconditionally trigger a constraint violation,
 * regardless of the actual parameter values — this is intentional for reproduction purposes.
 */
@SupportedValidationTarget(ValidationTarget.PARAMETERS)
public class TestCrossValidator implements ConstraintValidator<TestCrossValidation, Object[]> {

    @Override
    public boolean isValid(Object[] parameters, ConstraintValidatorContext context) {
        // Intentionally always invalid: forces a constraint violation on every invocation
        return false;
    }
}
