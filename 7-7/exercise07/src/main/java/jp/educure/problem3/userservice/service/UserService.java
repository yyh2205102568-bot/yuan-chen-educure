package jp.educure.problem3.userservice.service;

import org.springframework.stereotype.Service;

import jp.educure.problem3.userservice.repository.UserRepository;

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