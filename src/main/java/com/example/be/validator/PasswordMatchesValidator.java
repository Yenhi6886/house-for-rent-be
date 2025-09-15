package com.example.be.validator;

import com.example.be.dto.request.RegisterRequest;
import com.example.be.dto.request.ChangePasswordRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, Object> {

    @Override
    public boolean isValid(Object obj, ConstraintValidatorContext context) {
        if (obj instanceof RegisterRequest) {
            RegisterRequest request = (RegisterRequest) obj;
            return request.getPassword() != null && request.getPassword().equals(request.getConfirmPassword());
        } else if (obj instanceof ChangePasswordRequest) {
            ChangePasswordRequest request = (ChangePasswordRequest) obj;
            return request.getNewPassword() != null && request.getNewPassword().equals(request.getConfirmNewPassword());
        }
        return false;
    }
}
