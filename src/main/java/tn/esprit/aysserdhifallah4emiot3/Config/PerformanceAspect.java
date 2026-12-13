package tn.esprit.aysserdhifallah4emiot3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {
    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.aysserdhifallah4emiot3.Services.Impls..*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            log.info("Temps d'exécution de {}() : {} ms", joinPoint.getSignature().getName(), duree);
            if (duree > SEUIL_MS) {
                log.warn("La méthode {}() est lente ({} ms > {} ms)",
                        joinPoint.getSignature().getName(), duree, SEUIL_MS);
            }
        }
    }
}
