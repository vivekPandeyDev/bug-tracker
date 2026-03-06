package io.github.vivek.bug_tracker.user.api.advice;

import io.github.vivek.bug_tracker.user.exception.UserServiceException;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserServiceException.class)
    public ResponseEntity<ProblemDetail> handleUserServiceException(UserServiceException ex) {

        ProblemDetail problem = ex.toProblemDetail();

        return ResponseEntity.status(ex.getStatus()).body(problem);
    }
}