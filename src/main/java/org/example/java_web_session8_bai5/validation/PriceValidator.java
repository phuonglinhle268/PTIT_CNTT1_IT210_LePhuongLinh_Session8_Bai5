package org.example.java_web_session8_bai5.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.java_web_session8_bai5.dto.TourDTO;

public class PriceValidator implements ConstraintValidator<ValidPrice, TourDTO> {

    @Override
    public boolean isValid(TourDTO dto, ConstraintValidatorContext context) {

        if (dto == null) {
            return true;
        }

        if (dto.getAdultPrice() == null || dto.getChildPrice() == null) {
            return true;
        }

        boolean valid = dto.getChildPrice() <= dto.getAdultPrice();

        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();
        }

        return valid;
    }
}