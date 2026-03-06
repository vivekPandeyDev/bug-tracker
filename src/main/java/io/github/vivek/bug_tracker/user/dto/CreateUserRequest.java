package io.github.vivek.bug_tracker.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(

        @Email(message = "Invalid email")
        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password,

        @Valid
        PersonalInfoDto personalInfo,

        @Valid
        ContactInfoDto contactInfo,

        @Valid
        ProfileInfoDto profileInfo
) {}