package com.devgwon.practice.javaMail.mail.template;

import com.devgwon.practice.javaMail.entity.MailOutbox;
import com.devgwon.practice.javaMail.enums.MailTemplateType;

public interface MailTemplate {

    MailTemplateType getMailTemplateType();

    String createMailTitle(MailOutbox outbox);

    String createMailContent(MailOutbox outbox);


}
