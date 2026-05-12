package com.devgwon.practice.javaMail.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PagesCreateRequest {

    @NotBlank(message = "author는 필수입니다")
    private String author;

    @NotBlank(message = "title은 필수입니다")
    private String title;

    private String content;


}
