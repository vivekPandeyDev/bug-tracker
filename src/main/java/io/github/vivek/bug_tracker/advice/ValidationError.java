package io.github.vivek.bug_tracker.advice;

public record ValidationError(
        String field,
        String error
) {}
