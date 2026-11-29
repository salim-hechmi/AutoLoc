package com.example.autoloc.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import java.util.Arrays;
@Aspect
@Component
@Slf4j
public class LoggingAspect {
    // Advice exécuté avant chaque méthode de la couche service
    @Before("execution(* com.example.autoloc.services.*.*(..))")
    public void LogBefore(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();
        Object[] parameters = joinPoint.getArgs();

        log.info("Before - Méthode appelée : " + methodName);
        log.info("Paramètres : " + Arrays.toString(parameters));
    }
    // Advice exécuté après chaque méthode de la couche service
    @After("execution(* com.example.autoloc.services.*.*(..))")
    public void LogAfter(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        log.info("After - Méthode terminée : " + methodName);
    }
}
