package com.re.minipj.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    LoggingAspect.class);

    @Before(
            "execution(* com.re.minipj.controller..*(..))")
    public void beforeController(
            JoinPoint joinPoint) {

        logger.info(
                "Method called: {}",
                joinPoint.getSignature().getName());
    }

    @AfterReturning(
            pointcut =
                    "execution(* com.re.minipj.service..*(..))",
            returning = "result")
    public void afterService(
            Object result) {

        logger.info(
                "Service returned: {}",
                result);
    }

    @Around(
            "execution(* com.re.minipj.controller..*(..))")
    public Object measureExecution(
            ProceedingJoinPoint pjp)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = pjp.proceed();

        long end = System.currentTimeMillis();

        logger.info(
                "{} executed in {} ms",
                pjp.getSignature().getName(),
                end - start);

        return result;
    }
}
