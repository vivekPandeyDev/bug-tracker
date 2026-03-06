package io.github.vivek.bug_tracker.user.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ContactInfoDto(

        @Pattern(
                regexp = "^\\+?\\d{7,15}$",
                message = "Invalid phone number"
        )
        String phoneNumber,

        @Size(max = 100)
        String location,

        String timezone
) {}