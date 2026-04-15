package org.example.java_web_session8_bai5.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.java_web_session8_bai5.dto.TourDTO;

import java.time.LocalDate;

public class DateValidator implements ConstraintValidator<ValidDate, TourDTO> {

    @Override
    public boolean isValid(TourDTO dto, ConstraintValidatorContext context) {

        if (dto == null) {
            return true;
        }

        LocalDate start = dto.getStartDate();
        LocalDate end = dto.getEndDate();

        if (start == null || end == null) {
            return true;
        }

        boolean valid = end.isAfter(start);

        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
        }

        return valid;
    }
}
