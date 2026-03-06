package io.github.vivek.bug_tracker.user.mapper;

import io.github.vivek.bug_tracker.user.dto.CreateUserRequest;
import io.github.vivek.bug_tracker.user.dto.UpdateUserProfileRequest;
import io.github.vivek.bug_tracker.user.dto.UserResponse;
import io.github.vivek.bug_tracker.user.entity.ContactInfo;
import io.github.vivek.bug_tracker.user.entity.PersonalInfo;
import io.github.vivek.bug_tracker.user.entity.ProfileInfo;
import io.github.vivek.bug_tracker.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper modelMapper;

    public User toEntity(CreateUserRequest request) {

        User user = new User();

        user.setEmail(request.email());

        user.setPersonalInfo(modelMapper.map(request.personalInfo(), PersonalInfo.class));

        user.setContactInfo(modelMapper.map(request.contactInfo(), ContactInfo.class));

        user.setProfileInfo(modelMapper.map(request.profileInfo(), ProfileInfo.class));

        return user;
    }

    public void updateEntity(User user, UpdateUserProfileRequest request) {

        if (request.personalInfo() != null) {
            user.setPersonalInfo(modelMapper.map(request.personalInfo(), PersonalInfo.class));
        }

        if (request.contactInfo() != null) {
            user.setContactInfo(modelMapper.map(request.contactInfo(), ContactInfo.class));
        }

        if (request.profileInfo() != null) {
            user.setProfileInfo(modelMapper.map(request.profileInfo(), ProfileInfo.class));
        }
    }

    public UserResponse toResponse(User user) {
        return modelMapper.map(user, UserResponse.class);
    }
}