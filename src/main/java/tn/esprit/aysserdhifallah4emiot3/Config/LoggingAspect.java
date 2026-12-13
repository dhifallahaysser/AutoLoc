package tn.esprit.aysserdhifallah4emiot3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {
    @Pointcut("execution(* tn.esprit.aysserdhifallah4emiot3.Services.Impls..*(..))")
    public void coucheService() {
    }

    @Before("coucheService()")
    public void logAvant(JoinPoint joinPoint) {
        log.info("Avant : appel de la méthode {}() avec {} paramètre(s)",
                joinPoint.getSignature().getName(), joinPoint.getArgs().length);
    }

    @After("coucheService()")
    public void logApres(JoinPoint joinPoint) {
        log.info("Après : fin d'exécution de la méthode {}()", joinPoint.getSignature().getName());
    }
}
