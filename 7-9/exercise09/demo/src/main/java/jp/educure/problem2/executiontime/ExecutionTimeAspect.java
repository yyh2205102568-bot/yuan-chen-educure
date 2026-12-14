
package jp.educure.problem2.executiontime;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionTimeAspect {

    @Around("execution(* jp.educure.problem2.executiontime.CalculatorService.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint pjp) throws Throwable {

        long startTime = System.nanoTime();

        Object result = pjp.proceed();

        long endTime = System.nanoTime();

        long executionTime =
                (endTime - startTime) / 1_000_000;

        System.out.println(
            "execution: " + pjp.getSignature()
            + " executed in " + executionTime + "ms"
        );

        return result;
    }
}
