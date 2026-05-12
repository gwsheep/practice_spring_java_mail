package com.devgwon.practice.javaMail.mail.template;

import com.devgwon.practice.javaMail.entity.MailOutbox;
import com.devgwon.practice.javaMail.enums.MailTemplateType;
import org.springframework.stereotype.Component;

@Component
public class MailCreateTemplate implements MailTemplate{

    @Override
    public MailTemplateType getMailTemplateType() {
        return MailTemplateType.CREATE;
    }

    @Override
    public String createMailTitle(MailOutbox outbox) {
        return """
                [TEST] 게시글이 생성 되었습니다
                """;
    }

    @Override
    public String createMailContent(MailOutbox outbox) {
        return """
                안녕하세요.
                
                %s 게시글이 생성되었습니다.
                
                제목 : %s
                내용 : %s
                
                링크를 참고 부탁 드립니다.
                감사합니다.
                
                """.formatted(outbox.getId(),
                                outbox.getPages().getTitle(),
                                outbox.getPages().getContent());
    }

}
