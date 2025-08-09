package com.education.kafka;

public class RetryableExceprion extends RuntimeException {

    public RetryableExceprion() {

    }

    public RetryableExceprion(Throwable cause) {
        super(cause);
    }
}
