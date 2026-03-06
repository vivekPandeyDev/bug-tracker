package io.github.vivek.bug_tracker.user.service;

import io.github.vivek.bug_tracker.user.dto.CreateUserRequest;
import io.github.vivek.bug_tracker.user.dto.UpdateUserProfileRequest;
import io.github.vivek.bug_tracker.user.dto.UserResponse;
import io.github.vivek.bug_tracker.user.entity.User;
import io.github.vivek.bug_tracker.user.enums.UserStatus;
import io.github.vivek.bug_tracker.user.exception.UserServiceException;
import io.github.vivek.bug_tracker.user.mapper.UserMapper;
import io.github.vivek.bug_tracker.user.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw UserServiceException.alreadyExists(request.email());
        }

        User user = userMapper.toEntity(request);

        user.setPasswordHash(request.password()); // later replace with PasswordEncoder
        user.setStatus(UserStatus.ACTIVE);
        user.setEmailVerified(false);
        user.setCreatedAt(Instant.now());
        user.setUpdatedAt(Instant.now());

        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse getUser(Long id) {

        User user = userRepository.findById(id).orElseThrow(() -> UserServiceException.notFound(id));

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserProfileRequest request) {

        User user = userRepository.findById(id).orElseThrow(() -> UserServiceException.notFound(id));

        userMapper.updateEntity(user, request);

        user.setUpdatedAt(Instant.now());

        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id).orElseThrow(() -> UserServiceException.notFound(id));

        user.setStatus(UserStatus.DELETED);
        user.setUpdatedAt(Instant.now());

        userRepository.save(user);
    }
}