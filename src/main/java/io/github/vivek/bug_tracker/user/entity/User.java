package io.github.vivek.bug_tracker.user.entity;

import io.github.vivek.bug_tracker.user.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Embedded
    private PersonalInfo personalInfo;

    @Embedded
    private ContactInfo contactInfo;

    @Embedded
    private ProfileInfo profileInfo;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    private boolean emailVerified;

    private Instant lastLoginAt;

    private Instant createdAt;

    private Instant updatedAt;
}