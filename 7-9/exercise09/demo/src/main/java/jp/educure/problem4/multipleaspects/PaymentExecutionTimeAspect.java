
package jp.educure.problem4.multipleaspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class PaymentExecutionTimeAspect {

    @Around("execution(* jp.educure.problem4.multipleaspects.PaymentService.processPayment(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint pjp) throws Throwable {

        long startTime = System.nanoTime();

        Object result = pjp.proceed();

        long endTime = System.nanoTime();

        long executionTime =
                (endTime - startTime) / 1_000_000;

        System.out.println(
            "[実行時間] "
            + pjp.getSignature().getName()
            + ": "
            + executionTime
            + "ms"
        );

        return result;
    }
}
