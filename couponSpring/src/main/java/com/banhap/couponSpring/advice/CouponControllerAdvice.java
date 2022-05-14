package com.banhap.couponSpring.advice;

import com.banhap.couponSpring.exception.CouponGenerateException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CouponControllerAdvice {

    @ExceptionHandler(value = {CouponGenerateException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    ErrDetails errDetails(Exception e){

        return new ErrDetails(e.getMessage());
    }

}
