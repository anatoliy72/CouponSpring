package com.banhap.groupon.exceptions;

import lombok.Getter;

@Getter
public enum ErrMessage {

    ID_NOT_FOUND ("id not found"),
    ID_ALREADY_EXISTS ("ID already exists"),
    EMAIL_ALREADY_EXISTS ("Email already exists"),
    COUPON_ALREADY_EXISTS ("Coupon_already_exists"),
    COUPON_AMOUNT_ZERO ("Coupon_amount_zero"),
    COUPON_EXPIRED_DATE ("Coupon_expired_date"),
    NAME_ALREADY_EXISTS ("Name already exists"),
    UPDATE_COMPANY_NAME ("Company name update not allowed"),
    COMPANY_NAME_NOT_EXISTS ("Company name not exists"),
    ID_UPDATE ("ID update not allowed"),
    GLOBAL_EXCEPTION ("Global exception"),
    EMAIL_OR_PASSWORD_UNCORRECTED("Email_or_password_uncorrected"),
    PASSWORD_ALREADY_EXISTS ("PASSWORD already exists");

    private  String msg;

    ErrMessage(String msg){
        this.msg = msg;
    }

}
