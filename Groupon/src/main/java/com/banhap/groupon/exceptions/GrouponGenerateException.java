package com.banhap.groupon.exceptions;

public class GrouponGenerateException extends Exception{

    public GrouponGenerateException(ErrMessage errMessage) {
        super(errMessage.getMsg());
    }
}
