package io.github.vivek.bug_tracker.user.dto;

import jakarta.validation.Valid;

public record UpdateUserProfileRequest(

        @Valid
        PersonalInfoDto personalInfo,

        @Valid
        ContactInfoDto contactInfo,

        @Valid
        ProfileInfoDto profileInfo
) {
}