package com.banhap.couponSpring.advice;

import lombok.Data;

@Data
public class ErrDetails {
    private final String key  = "Error";
    private  String value;

    public ErrDetails(String value) {
        this.value = value;
    }
}
