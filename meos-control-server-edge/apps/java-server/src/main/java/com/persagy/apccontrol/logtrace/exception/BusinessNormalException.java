package com.persagy.apccontrol.logtrace.exception;

import lombok.Getter;

@Getter
public class BusinessNormalException extends RuntimeException {

    private final String code;

    public BusinessNormalException(String message) {
        this(message, null, null);
    }

    public BusinessNormalException(String message, String code, Throwable cause) {
        super(message, cause);
        this.code = code;
    }
}

