
package jp.educure.problem2.executiontime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main2 {

    public static void main(String[] args) {

        try (ConfigurableApplicationContext context =
                SpringApplication.run(Main2.class, args)) {

            CalculatorService calculator =
                context.getBean(CalculatorService.class);

            calculator.add(5, 3);

            calculator.subtract(10, 5);

            calculator.multiply(6, 4);

            calculator.divide(12, 4);

            try {
                calculator.divide(10, 0);
            } catch (ArithmeticException e) {
                System.out.println(
                    "Caught expected exception: "
                    + e.getMessage()
                );
            }
        }
    }
}
