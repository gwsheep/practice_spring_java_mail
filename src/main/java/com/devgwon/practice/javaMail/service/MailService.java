package com.devgwon.practice.javaMail.service;

import com.devgwon.practice.javaMail.aop.MailSendingLogging;
import com.devgwon.practice.javaMail.entity.MailOutbox;
import com.devgwon.practice.javaMail.entity.Pages;
import com.devgwon.practice.javaMail.enums.MailStatus;
import com.devgwon.practice.javaMail.enums.MailTemplateType;
import com.devgwon.practice.javaMail.enums.PagesStatus;
import com.devgwon.practice.javaMail.enums.PagesType;
import com.devgwon.practice.javaMail.exception.CustomException;
import com.devgwon.practice.javaMail.exception.ErrorCode;
import com.devgwon.practice.javaMail.mail.template.MailTemplate;
import com.devgwon.practice.javaMail.mail.template.MailTemplateFactory;
import com.devgwon.practice.javaMail.repository.MailRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@RequiredArgsConstructor
@Service
public class MailService {

    @Value("${devgwon.mail.id}")
    private String mailId;

    private final MailRepository mailRepository;
    private final JavaMailSender javaMailSender;
    private final MailTemplateFactory mailTemplateFactory;

    private static final int MAX_RETRY_COUNT = 2;

    @MailSendingLogging
    @Transactional
    public boolean sendMail(Pages pages) throws CustomException {

        MailOutbox outbox = this.saveMailOutbox(pages);
        if(outbox == null) {
            throw new CustomException(ErrorCode.MAIL_WRITE_FAILED, "Mail outbox 저장을 실패하였습니다");
        }

        SimpleMailMessage mailMessage = createMailMessage(outbox);
        updateStatusToSending(outbox);
        return sendJavaMail(mailMessage, outbox, 0);

    }

    private MailOutbox saveMailOutbox(Pages pages) {

        MailOutbox outbox = new MailOutbox();
        outbox.setPages(pages);
        outbox.setMailId(mailId);
        outbox.setMailStatus(MailStatus.READY.toString());
        outbox.setEventType(PagesType.PAGE.toString());
        outbox.setEventStatus(PagesStatus.CREATE.toString());
        outbox.setRetryCount(0L);

        return mailRepository.save(outbox);
    }

    private boolean sendJavaMail(SimpleMailMessage mailMessage, MailOutbox outbox, int retryCount) throws CustomException {

        try {
            javaMailSender.send(mailMessage);
            updateStatusToSent(outbox);
            return true;
            //throw new MailException("[TEST] error") {};
        } catch (MailException e) {
            if(retryCount >= MAX_RETRY_COUNT) {
                updateStatusToFailed(outbox, e);
                throw new CustomException(ErrorCode.MAIL_NOT_SENT, "메일 발송이 실패하였습니다");
            } else {
                sendJavaMail(mailMessage, outbox, retryCount+1);
            }
            return false;
        }

    }

    private SimpleMailMessage createMailMessage(MailOutbox outbox) throws CustomException {

        MailTemplate template = mailTemplateFactory.getTemplate(MailTemplateType.CREATE);

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setSubject(template.createMailTitle(outbox));
        mailMessage.setText(template.createMailContent(outbox));
        mailMessage.setFrom(outbox.getMailId());
        mailMessage.setTo(outbox.getMailId());

        return mailMessage;

    }

    private void updateStatusToSending(MailOutbox outbox) {
        mailRepository.updateReadyToSending(MailStatus.SENDING.toString(), LocalDateTime.now(), outbox.getId());
    }

    private void updateStatusToSent(MailOutbox outbox) {
        mailRepository.updateSendingToSent(MailStatus.SENT.toString(), LocalDateTime.now(), LocalDateTime.now(), outbox.getId());
    }

    private void updateStatusToFailed(MailOutbox outbox, Exception e) {
        String errorMessage = e.getMessage().trim().substring(0, 10);
        mailRepository.updateSendingToFailed(MailStatus.FAILED.toString(), LocalDateTime.now(), errorMessage, outbox.getId());
    }

}
