package com.example.demo.Service;

import com.example.demo.Sender.EmailSender;
import com.example.demo.Sender.SmsSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceConstructor {

    private final EmailSender emailSender;
    private final SmsSender smsSender;

    public NotificationServiceConstructor(
            EmailSender emailSender,
            SmsSender smsSender
    ) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void notifyUser() {

        System.out.println("Constructor Injection");

        emailSender.send();
        smsSender.send();
    }
}