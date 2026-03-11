package com.example.order.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
  private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

  @Around("execution(* com.example.order.web..*(..))")
  public Object aroundWeb(ProceedingJoinPoint pjp) throws Throwable {
    long start = System.currentTimeMillis();
    try { Object res = pjp.proceed(); log.info("API {} took {} ms", pjp.getSignature(), System.currentTimeMillis()-start); return res; }
    catch (Throwable t){ log.error("API {} failed in {} ms: {}", pjp.getSignature(), System.currentTimeMillis()-start, t.getMessage()); throw t; }
  }

  @Around("execution(* com.example.order.service..*(..))")
  public Object aroundService(ProceedingJoinPoint pjp) throws Throwable {
    long start = System.currentTimeMillis();
    Object res = pjp.proceed();
    log.debug("SERVICE {} took {} ms", pjp.getSignature(), System.currentTimeMillis()-start);
    return res;
  }
}
