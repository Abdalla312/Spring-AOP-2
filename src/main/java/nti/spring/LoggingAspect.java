package nti.spring;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* nti.spring.AccountService.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Before Method exec: " + joinPoint.getSignature().getName());
    }

    @After("execution(* nti.spring.AccountService.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("After Method exec: " + joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* nti.spring.AccountService.*(..))", returning = "amount")
    public void logAfterReturning(JoinPoint joinPoint, double amount) {
        System.out.println();
    }

    @AfterThrowing(pointcut = "execution(* nti.spring.AccountService.*(..))",throwing = "ex")
    public void logFailure(JoinPoint joinPoint, Throwable ex) {
        System.out.println("AfterThrowing Exception in " + joinPoint.getSignature().getName() + ": " + ex.getMessage());
    }

    @Around("execution(* nti.spring.AccountService.*(..))")
    public Object timingAspect(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("Timer started for " + pjp.getSignature().getName());

        Object result = pjp.proceed();

        System.out.println("Finished in " + (System.currentTimeMillis() - start) + "ms");
        return result;
    }


    @Around("@annotation(auth)")
    public Object preAuthAnnotation(ProceedingJoinPoint pjp, RequireAuth auth) throws Throwable {
        if (auth.role().equals(pjp.getArgs()[0]) || "ADMIN".equals(pjp.getArgs()[0])){
            System.out.println("Auth passed and proceeded");
            return  (double) pjp.proceed();
        }
        System.out.println("Role can't trigger action required");
        return 0.0;
    }
}
