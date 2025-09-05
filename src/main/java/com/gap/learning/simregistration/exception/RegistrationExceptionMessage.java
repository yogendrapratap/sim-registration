package com.gap.learning.simregistration.exception;

public class RegistrationExceptionMessage {
    private String message;
    private String details;
    private String errorCode;

    public RegistrationExceptionMessage(String message, String details, String errorCode) {
        this.message = message;
        this.details = details;
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }

    public RegistrationExceptionMessage setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getDetails() {
        return details;
    }

    public RegistrationExceptionMessage setDetails(String details) {
        this.details = details;
        return this;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public RegistrationExceptionMessage setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
}
