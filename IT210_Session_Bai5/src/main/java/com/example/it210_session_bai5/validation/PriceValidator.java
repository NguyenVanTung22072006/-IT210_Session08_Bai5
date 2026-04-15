package com.example.it210_session_bai5.validation;

import com.example.it210_session_bai5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator implements ConstraintValidator<ValidPrice, TourDto> {
    @Override
    public boolean isValid(TourDto t, ConstraintValidatorContext context) {
        if (t == null) return true;
        return t.getChildPrice() <= t.getAdultPrice();
    }
}