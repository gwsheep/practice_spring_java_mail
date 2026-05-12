package com.devgwon.practice.javaMail.controller;

import com.devgwon.practice.javaMail.dto.PagesCreateRequest;
import com.devgwon.practice.javaMail.dto.ResponseVO;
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

    @PostMapping("/save")
    public ResponseEntity<ResponseVO> savePage(@Valid @RequestBody PagesCreateRequest request) throws Exception {
        boolean result = pagesService.savePageAndSendMail(request);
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
