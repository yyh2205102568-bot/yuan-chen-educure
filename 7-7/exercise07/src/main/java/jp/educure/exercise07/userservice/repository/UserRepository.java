package jp.educure.exercise07.userservice.repository;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public String getUserData() {
        return "Sample User Data";
    }
}