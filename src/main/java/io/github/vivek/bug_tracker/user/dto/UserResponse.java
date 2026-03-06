package io.github.vivek.bug_tracker.user.dto;

public record UserResponse(

        Long id,
        String email,

        PersonalInfoDto personalInfo,
        ContactInfoDto contactInfo,
        ProfileInfoDto profileInfo,

        String status,
        boolean emailVerified
) {}