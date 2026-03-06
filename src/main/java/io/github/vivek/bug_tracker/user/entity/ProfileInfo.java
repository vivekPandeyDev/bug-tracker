package io.github.vivek.bug_tracker.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Embeddable
@Getter
@Setter
public class ProfileInfo {

    private String avatarUrl;

    @Column(length = 500)
    private String bio;

    private Instant joinedAt;
}