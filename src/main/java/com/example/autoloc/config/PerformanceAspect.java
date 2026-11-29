package com.example.autoloc.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
@Aspect
@Component
@Slf4j
public class PerformanceAspect {
    // Advice exécuté autour de chaque méthode du service
    @Around("execution(* com.example.autoloc.services.*.*(..))")
    public Object mesurerPerformance(ProceedingJoinPoint joinPoint)
            throws Throwable {
        // Enregistrer le temps de début
        long start = System.currentTimeMillis();
        // Exécuter la méthode interceptée
        try {
            return joinPoint.proceed();
        } finally {
            // Calculer le temps d'exécution
            long end = System.currentTimeMillis();
            long executionTime = end - start;
            // Récupérer le nom de la méthode
            String methodName = joinPoint.getSignature().getName();
            // Afficher le temps d'exécution
            log.info("Méthode : " + methodName);
            log.info("Temps d'exécution : " + executionTime + " ms");
            // Vérifier si le temps dépasse 1000 ms
            if (executionTime > 1000) {
                log.warn("Attention ! La méthode " + methodName
                        + " dépasse 1000 ms !");
            }
        }
    }
}
