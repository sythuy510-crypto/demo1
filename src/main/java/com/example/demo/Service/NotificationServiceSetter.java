package com.example.demo.Service;

import com.example.demo.Sender.EmailSender;
import com.example.demo.Sender.SmsSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceSetter {

    private EmailSender emailSender;
    private SmsSender smsSender;

    @Autowired
    public void setEmailSender(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @Autowired
    public void setSmsSender(SmsSender smsSender) {
        this.smsSender = smsSender;
    }

    public void notifyUser() {

        System.out.println("Setter Injection");

        emailSender.send();
        smsSender.send();
    }
}