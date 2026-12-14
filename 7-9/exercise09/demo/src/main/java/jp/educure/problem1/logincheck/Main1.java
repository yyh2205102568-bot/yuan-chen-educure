
package jp.educure.problem1.logincheck;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main1 {

    public static void main(String[] args) {

        try (ConfigurableApplicationContext context =
                SpringApplication.run(Main1.class, args)) {

            UserSession session =
                context.getBean(UserSession.class);

            UserService userService =
                context.getBean(UserService.class);

            // 1. ログイン前
            try {
                System.out.println(
                    userService.getUserDetails()
                );
            } catch (IllegalStateException e) {
                System.out.println(
                    "Exception: " + e.getMessage()
                );
            }

            // 2. ログイン後
            session.login();

            try {
                System.out.println(
                    userService.getUserDetails()
                );
            } catch (IllegalStateException e) {
                System.out.println(
                    "Exception: " + e.getMessage()
                );
            }

            // 3. ログアウト後
            session.logout();

            try {
                System.out.println(
                    userService.getUserDetails()
                );
            } catch (IllegalStateException e) {
                System.out.println(
                    "Exception: " + e.getMessage()
                );
            }
        }
    }
}
