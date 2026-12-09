package jp.educure.exercise07.userservice.service;

import org.springframework.stereotype.Service;
import jp.educure.exercise07.userservice.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getUserData() {
        return userRepository.getUserData();
    }
}