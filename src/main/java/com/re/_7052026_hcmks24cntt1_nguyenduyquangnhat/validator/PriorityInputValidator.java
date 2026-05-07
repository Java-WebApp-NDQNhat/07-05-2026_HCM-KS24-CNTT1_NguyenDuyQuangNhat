package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.validator;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.annotation.PriorityInput;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriorityInputValidator implements ConstraintValidator<PriorityInput, String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if (s == null || s.isBlank()) {
            return false;
        }
        return s.equalsIgnoreCase("high") || s.equalsIgnoreCase("medium") || s.equalsIgnoreCase("low");
    }
}
