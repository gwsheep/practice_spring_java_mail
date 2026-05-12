package com.devgwon.practice.javaMail.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class MailSendingLoggingAspect {

    @Around("@annotation(MailSendingLogging)")
    public Object logMailSend(ProceedingJoinPoint joinPoint) throws Throwable {

        String clazzName = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        String randomId = UUID.randomUUID().toString();
        long startTime = System.currentTimeMillis();

        try {
            Object proceed = joinPoint.proceed();
            long endTime = System.currentTimeMillis();
            log.info("[{}] class = {}, method = {}, 경과 시간 = {}ms", randomId, clazzName, methodName, (endTime-startTime)/1000);
            return proceed;
        } catch (Throwable e) {
            long endTime = System.currentTimeMillis();
            log.warn("[{}] class = {}, method = {}, 경과 시간 = {}ms", randomId, clazzName, methodName, (endTime-startTime)/1000);
            log.warn("[{}] error = {}, {}", randomId, e.getCause(), e.getMessage());
            throw e;
        }

    }

}
