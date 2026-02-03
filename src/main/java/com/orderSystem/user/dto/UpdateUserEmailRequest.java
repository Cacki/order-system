package com.orderSystem.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class UpdateUserEmailRequest {

    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    public UpdateUserEmailRequest() {
    }

    public UpdateUserEmailRequest(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}