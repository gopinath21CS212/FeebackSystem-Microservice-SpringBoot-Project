package com.microservices.feedback.excptionhandler;

public class UserException extends RuntimeException {

    public UserException(String message) {
        super(message);
    }
}