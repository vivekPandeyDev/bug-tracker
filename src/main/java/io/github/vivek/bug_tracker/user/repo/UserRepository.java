package io.github.vivek.bug_tracker.user.repo;

import io.github.vivek.bug_tracker.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
