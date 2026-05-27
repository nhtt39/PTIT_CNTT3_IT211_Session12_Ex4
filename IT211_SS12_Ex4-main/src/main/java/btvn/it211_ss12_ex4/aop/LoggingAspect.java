package btvn.it211_ss12_ex4.aop;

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

    @Before("execution(* btvn.it211_ss12_ex4.controller.StudentController.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("AOP @Before - Method: {}, Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(
            pointcut = "execution(* btvn.it211_ss12_ex4.service.StudentService.*(..))",
            throwing = "exception"
    )
    public void logAfterThrowingService(JoinPoint joinPoint, Throwable exception) {
        logger.warn("AOP @AfterThrowing - Method: {}, Exception: {}",
                joinPoint.getSignature().getName(),
                exception.getMessage());
    }

    @Around("execution(* btvn.it211_ss12_ex4.controller.StudentController.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        logger.info("AOP @Around - Method: {} thực thi trong {} ms",
                joinPoint.getSignature().getName(),
                duration);

        return result;
    }
}
