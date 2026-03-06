package io.github.vivek.bug_tracker.user.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class ContactInfo {

    private String phoneNumber;

    private String location;

    private String timezone;
}