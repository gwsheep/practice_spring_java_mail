package com.devgwon.practice.javaMail.service;

import com.devgwon.practice.javaMail.dto.PagesCreateRequest;
import com.devgwon.practice.javaMail.entity.Pages;
import com.devgwon.practice.javaMail.exception.CustomException;
import com.devgwon.practice.javaMail.exception.ErrorCode;
import com.devgwon.practice.javaMail.repository.PagesRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
public class PagesService {

    private final MailService mailService;
    private final PagesRepository pagesRepository;

    @Transactional
    public boolean savePageAndSendMail(PagesCreateRequest request) throws Exception {

        //1. event : save Page
        Pages pages = null;
        try {
            pages = savePage(request);
        } catch (Exception e) {
            throw new CustomException(ErrorCode.PAGE_WRITE_FAILED, "Page 저장을 실패하였습니다", e);
        }
        if(pages.getPageId() == null) {
            throw new CustomException(ErrorCode.PAGE_WRITE_FAILED, "저장된 Page가 없습니다");
        }

        //2. mail : send result
        return mailService.sendMail(pages);

    }

    private Pages savePage(PagesCreateRequest request) {
        Pages pages = new Pages();
        pages.setAuthor(request.getAuthor());
        pages.setTitle(request.getTitle());
        pages.setContent(request.getContent());
        return pagesRepository.save(pages);
    }

}
