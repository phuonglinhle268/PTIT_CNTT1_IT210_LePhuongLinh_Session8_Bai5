package org.example.java_web_session8_bai5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = PriceValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface ValidPrice {

    String message() default "Giá trẻ em phải <= giá người lớn";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}