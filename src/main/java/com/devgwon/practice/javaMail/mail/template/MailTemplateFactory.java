package com.devgwon.practice.javaMail.mail.template;

import com.devgwon.practice.javaMail.enums.MailTemplateType;
import com.devgwon.practice.javaMail.exception.CustomException;
import com.devgwon.practice.javaMail.exception.ErrorCode;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class MailTemplateFactory {

    private final Map<MailTemplateType, MailTemplate> mailTemplateMap;

    public MailTemplateFactory(List<MailTemplate> templateList) {
        this.mailTemplateMap = templateList.stream().collect(Collectors.toMap(
                                    MailTemplate::getMailTemplateType, Function.identity()));
    }

    public MailTemplate getTemplate(MailTemplateType mailTemplateType) throws CustomException {
        MailTemplate template = mailTemplateMap.get(mailTemplateType);
        if(template == null) {
            throw new CustomException(ErrorCode.TEMPLATE_NOT_SUPPORTED, "템플릿이 존재하지 않습니다");
        }
        return template;
    }

}
