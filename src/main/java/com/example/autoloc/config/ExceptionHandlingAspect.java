package com.example.autoloc.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {
    // Advice exécuté lorsqu'une méthode du service déclenche une exception
    @AfterThrowing(
            pointcut = "execution(* com.example.autoloc.services.*.*(..))",
            throwing = "exception"
    )
    public void handleException(
            JoinPoint joinPoint,
            Throwable exception) {

        // Récupérer le nom de la méthode
        String methodName = joinPoint.getSignature().getName();

        // Afficher les informations de l'exception
        log.error("Méthode concernée : " + methodName);
        log.error("Type de l'exception : "
                + exception.getClass().getSimpleName());
        log.error("Message d'erreur : " + exception.getMessage());
    }
}
