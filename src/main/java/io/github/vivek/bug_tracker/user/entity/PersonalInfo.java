package io.github.vivek.bug_tracker.user.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Embeddable
@Getter
@Setter
public class PersonalInfo {

    private String firstName;

    private String lastName;

    private LocalDate dateOfBirth;

    private String gender;
}