package com.example.analytics.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.*; import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
  private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

  @Around("execution(* com.example.analytics.web..*(..))")
  public Object aroundWeb(ProceedingJoinPoint pjp) throws Throwable {
    long s=System.currentTimeMillis(); try{ var r=pjp.proceed(); log.info("API {} took {} ms", pjp.getSignature(), System.currentTimeMillis()-s); return r;} catch(Throwable t){ log.error("API {} failed in {} ms: {}", pjp.getSignature(), System.currentTimeMillis()-s, t.getMessage()); throw t; }
  }

  @Around("execution(* com.example.analytics.service..*(..))")
  public Object aroundService(ProceedingJoinPoint pjp) throws Throwable { long s=System.currentTimeMillis(); var r=pjp.proceed(); log.debug("SERVICE {} took {} ms", pjp.getSignature(), System.currentTimeMillis()-s); return r; }
}
