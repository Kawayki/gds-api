package com.csg.api.support.exception;

import com.csg.api.support.base.BaseException;

public class OauthException extends BaseException {


    public OauthException() {
        super();
    }

    public OauthException(String message) {
        super(message);
    }

    public OauthException(String message, Throwable cause) {
        super(message, cause);
    }

    public OauthException(Throwable cause) {
        super(cause);
    }

    protected OauthException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
