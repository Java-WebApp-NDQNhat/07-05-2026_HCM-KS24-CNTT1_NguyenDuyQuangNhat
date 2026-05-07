package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.validator;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.annotation.DLineAnnotation;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class DLineValidator implements ConstraintValidator<DLineAnnotation, LocalDate> {
    @Override
    public boolean isValid(LocalDate localDate, ConstraintValidatorContext constraintValidatorContext) {
        if (localDate == null) {
            return false;
        }
        return localDate.isAfter(LocalDate.now());
    }
}
