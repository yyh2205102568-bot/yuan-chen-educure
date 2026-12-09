package jp.educure.exercise07.greetingservice;

import org.springframework.stereotype.Service;

@Service
public class EnglishGreetingService implements GreetingService {

    @Override
    public String greet() {
        return "Hello!";
    }

}