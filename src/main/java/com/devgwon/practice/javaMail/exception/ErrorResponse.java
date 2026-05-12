package com.devgwon.practice.javaMail.exception;

import lombok.Getter;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Getter
public class ErrorResponse {

    private final String code;
    private final String message;
    private final LocalDateTime time;

    public ErrorResponse(String code, String message) {
        this.code = code;
        this.message = message;
        this.time = LocalDateTime.now();
    }

}
