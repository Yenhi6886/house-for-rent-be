package com.example.be.dto.response;

import java.util.Map;

public class ValidationErrorResponse extends ApiResponse<Map<String, String>> {

    public ValidationErrorResponse(String message, Map<String, String> errors) {
        super(false, message, errors);
    }

    public static ValidationErrorResponse create(String message, Map<String, String> errors) {
        return new ValidationErrorResponse(message, errors);
    }
}
