package io.github.vivek.bug_tracker.user.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProfileInfoDto(

        @Size(max = 500, message = "Bio cannot exceed 500 characters")
        String bio,

        @Pattern(
                regexp = "^(https?://.*)?$",
                message = "Avatar URL must be a valid HTTP/HTTPS URL"
        )
        String avatarUrl
) {}