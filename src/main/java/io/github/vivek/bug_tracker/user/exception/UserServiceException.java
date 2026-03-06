package io.github.vivek.bug_tracker.user.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.net.URI;
import java.time.Instant;

@Getter
public class UserServiceException extends RuntimeException {

    private static final String BASE_TYPE = "https://api.bugtracker/errors/user/";
    private final HttpStatus status;
    private final String title;
    private final String detail;
    private final String type;

    private UserServiceException(HttpStatus status, String title, String detail, String type) {
        super(detail);
        this.status = status;
        this.title = title;
        this.detail = detail;
        this.type = type;
    }

    public ProblemDetail toProblemDetail() {

        ProblemDetail problem = ProblemDetail.forStatus(status);

        problem.setTitle(title);
        problem.setDetail(detail);
        problem.setType(URI.create(BASE_TYPE + type));

        problem.setProperty("timestamp", Instant.now());

        return problem;
    }

    /* ---------- Static factory methods ---------- */

    public static UserServiceException notFound(Object id) {
        return new UserServiceException(HttpStatus.NOT_FOUND, "User not found", "User with id '" + id + "' was not found", "not-found");
    }

    public static UserServiceException alreadyExists(String email) {
        return new UserServiceException(HttpStatus.CONFLICT, "User already exists", "User with email '" + email + "' already exists", "already-exists");
    }

    public static UserServiceException invalidOperation(String message) {
        return new UserServiceException(HttpStatus.BAD_REQUEST, "Invalid user operation", message, "invalid-operation");
    }
}