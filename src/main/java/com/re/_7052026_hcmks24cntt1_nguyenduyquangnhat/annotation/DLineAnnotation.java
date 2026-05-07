package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.annotation;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.validator.DLineValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DLineValidator.class)
@Target(ElementType.FIELD)
public @interface DLineAnnotation {
    String message() default "Ngày hoàn thành phải là 1 ngày trong tương lai";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
