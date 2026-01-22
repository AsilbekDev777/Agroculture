package com.company.agriculture.agriculture.exception;

import java.time.Instant;
import java.util.List;

public class ApiError {
    private final Instant timestamp = Instant.now();
    private final int status;
    private final String error;
    private final String message;
    private final String path;
    private final List<FieldViolation> violations;

    public ApiError(int status, String error, String message, String path, List<FieldViolation> violations) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.violations = violations;
    }

    public Instant getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public String getPath() { return path; }
    public List<FieldViolation> getViolations() { return violations; }

    public record FieldViolation(String field, String message) {}
}
