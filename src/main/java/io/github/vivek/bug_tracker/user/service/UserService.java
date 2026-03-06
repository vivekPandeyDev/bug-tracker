package io.github.vivek.bug_tracker.user.service;

import io.github.vivek.bug_tracker.user.dto.CreateUserRequest;
import io.github.vivek.bug_tracker.user.dto.UpdateUserProfileRequest;
import io.github.vivek.bug_tracker.user.dto.UserResponse;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

    UserResponse getUser(Long id);

    UserResponse updateUser(Long id, UpdateUserProfileRequest request);

    void deleteUser(Long id);
}