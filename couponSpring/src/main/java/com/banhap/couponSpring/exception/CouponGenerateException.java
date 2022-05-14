package com.banhap.couponSpring.exception;

import java.util.function.Supplier;

public class CouponGenerateException extends Exception {

    public CouponGenerateException(ErrMessage errMessage) {
        super(errMessage.getMsg());
    }


}
