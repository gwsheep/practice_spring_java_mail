package com.devgwon.practice.javaMail.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    PAGE_WRITE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "PAGE_001", "페이지 작성 중 에러가 발생하였습니다"),
    MAIL_TEMPLATE_NOT_FOUND(HttpStatus.BAD_REQUEST, "MAIL_001", "지원하지 않는 템플릿입니다."),
    MAIL_WRITE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "MAIL_002", "메일 작성 중 에러가 발생하였습니다"),
    MAIL_READ_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "MAIL_003", "메일 발송 중 에러가 발생하였습니다"),
    MAIL_NOT_SENT(HttpStatus.INTERNAL_SERVER_ERROR, "MAIL_004", "메일 발송이 실패하였습니다"),
    TEMPLATE_NOT_SUPPORTED(HttpStatus.BAD_REQUEST, "TEMPLATE_001", "템플릿이 존재하지 않습니다");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    ErrorCode(HttpStatus httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }

}
