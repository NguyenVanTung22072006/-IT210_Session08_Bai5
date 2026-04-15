package com.example.it210_session_bai5.validation;

import com.example.it210_session_bai5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateValidator implements ConstraintValidator<ValidDateRange, TourDto> {
    @Override
    public boolean isValid(TourDto t, ConstraintValidatorContext context) {
        if (t == null) return true;
        if (t.getStartDate() == null || t.getEndDate() == null)
            return false;
        return t.getEndDate().isAfter(t.getStartDate());
    }
}