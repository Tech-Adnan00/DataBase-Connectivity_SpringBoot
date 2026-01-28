package com.test.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
Logger log=LoggerFactory.getLogger(LoggingAspect.class);

@Before("execution(* com.test.service.StudentService.*(..))")
public void beforeMethod() {
    log.info("BEFORE : Method Started");
}


  @After("execution(* com.test.service.StudentService.*(..))") public void
  afterMethod() { log.info("AFTER : Method Finished "); }
  
 

  
}
