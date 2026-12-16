
package jp.educure.problem4.multipleaspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.After;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class LoggingAspect {

    @After("execution(* jp.educure.problem4.multipleaspects.PaymentService.processPayment(..))")
    public void logAfterPayment() {

        System.out.println(
            "[ログ出力] processPayment メソッドの実行が完了しました。"
        );
    }
}
