
package jp.educure.problem3.exceptionhandling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main3 {

    public static void main(String[] args) {

        try (ConfigurableApplicationContext context =
                SpringApplication.run(Main3.class, args)) {

            UsermanagementService service =
                context.getBean(UsermanagementService.class);

            // 1. 正常保存
            try {
                service.createUser(
                    new User(
                        "John Doe",
                        "john.doe@example.com"
                    )
                );
            } catch (Exception e) {
                System.out.println(
                    "Caught expected exception: "
                    + e.getMessage()
                );
            }

            // 2. 模拟保存失败
            try {
                service.createUser(
                    new User(
                        "Error User",
                        "error@example.com"
                    )
                );
            } catch (Exception e) {
                System.out.println(
                    "Caught expected exception: "
                    + e.getMessage()
                );
            }

            // 3. 日文用户名测试
            try {
                service.createUser(
                    new User(
                        "田中太郎",
                        "tanaka@example.com"
                    )
                );
            } catch (Exception e) {
                System.out.println(
                    "Caught expected exception: "
                    + e.getMessage()
                );
            }
        }
    }
}
