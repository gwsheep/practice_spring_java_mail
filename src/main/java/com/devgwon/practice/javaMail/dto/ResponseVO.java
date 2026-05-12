package com.devgwon.practice.javaMail.dto;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ResponseVO {

    private HttpStatus status;

    private boolean result;

    private String message;

}
