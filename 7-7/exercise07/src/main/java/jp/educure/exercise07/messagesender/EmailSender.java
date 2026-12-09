package jp.educure.exercise07.messagesender;

import org.springframework.stereotype.Component;

@Component
public class EmailSender implements MessageSender {

    @Override
    public void send(String message) {
        System.out.println("Sending email: " + message);
    }

}
