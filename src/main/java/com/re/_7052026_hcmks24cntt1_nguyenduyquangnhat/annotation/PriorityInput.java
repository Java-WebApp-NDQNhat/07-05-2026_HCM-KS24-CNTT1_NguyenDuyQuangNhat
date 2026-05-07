package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.annotation;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.validator.PriorityInputValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PriorityInputValidator.class)
public @interface PriorityInput {
    String message() default "Yêu cầu nhập 'HIGH' hoặc 'MEDIUM' hoặc 'LOW'";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
