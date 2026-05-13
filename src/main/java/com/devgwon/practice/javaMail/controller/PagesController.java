package com.devgwon.practice.javaMail.controller;

import com.devgwon.practice.javaMail.dto.PagesCreateRequest;
import com.devgwon.practice.javaMail.dto.ResponseVO;
import com.devgwon.practice.javaMail.entity.Pages;
import com.devgwon.practice.javaMail.exception.CustomException;
import com.devgwon.practice.javaMail.exception.ErrorCode;
import com.devgwon.practice.javaMail.service.MailService;
import com.devgwon.practice.javaMail.service.PagesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/test")
@RestController
public class PagesController {

    private final PagesService pagesService;
    private final MailService mailService;

    @PostMapping("/save")
    public ResponseEntity<ResponseVO> savePage(@Valid @RequestBody PagesCreateRequest request) throws Exception {

        Pages pages = pagesService.savePages(request);
        if(pages.getPageId() == null) {
            throw new CustomException(ErrorCode.PAGE_WRITE_FAILED, "페이지 작성 중 에러가 발생하였습니다");
        }
        boolean result = mailService.sendMail(pages);
        return parseResponse(result);

    }

    //error는 handler로
    private ResponseEntity<ResponseVO> parseResponse(boolean result) {
        ResponseVO response = new ResponseVO();
        response.setStatus(HttpStatus.OK);
        response.setResult(result);
        response.setMessage("정상 처리되었습니다");
        return ResponseEntity.ok(response);
    }

}
