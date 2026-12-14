
package jp.educure.problem1.logincheck;

import org.springframework.stereotype.Component;

@Component
public class UserSession {

    private boolean loggedIn = false;

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public void login() {
        loggedIn = true;
    }

    public void logout() {
        loggedIn = false;
    }
}
