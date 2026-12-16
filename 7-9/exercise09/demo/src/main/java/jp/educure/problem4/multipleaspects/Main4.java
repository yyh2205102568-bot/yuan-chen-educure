
package jp.educure.problem4.multipleaspects;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main4 {

    public static void main(String[] args) {

        try (ConfigurableApplicationContext context =
                SpringApplication.run(Main4.class, args)) {

            PaymentService paymentService =
                context.getBean(PaymentService.class);

            paymentService.processPayment();
        }
    }
}
