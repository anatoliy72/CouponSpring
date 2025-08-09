package com.education.kafka;

public class NonRetryableExceprion extends RuntimeException {

    public NonRetryableExceprion() {
    }

    public NonRetryableExceprion(Throwable cause) {
        super(cause);
    }
}
