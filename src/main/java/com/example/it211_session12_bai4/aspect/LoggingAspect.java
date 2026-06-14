package com.example.it211_session12_bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.it211_session12_bai4.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("[AOP @Before] Entering method: {} | Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.it211_session12_bai4.service.*.*(..))",
            throwing = "ex"
    )
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {
        logger.warn("[AOP @AfterThrowing] Exception in service method {}: {}",
                joinPoint.getSignature().getName(),
                ex.getMessage());
    }

    @Around("execution(* com.example.it211_session12_bai4.controller.*.*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long elapsed = System.currentTimeMillis() - start;
            logger.info("[AOP @Around] Method: {} completed in {}ms",
                    joinPoint.getSignature().getName(), elapsed);
            return result;
        } catch (Throwable ex) {
            long elapsed = System.currentTimeMillis() - start;
            logger.info("[AOP @Around] Method: {} failed after {}ms",
                    joinPoint.getSignature().getName(), elapsed);
            throw ex;
        }
    }
}
