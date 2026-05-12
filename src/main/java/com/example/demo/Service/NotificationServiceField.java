package com.example.demo.Service;

import com.example.demo.Sender.EmailSender;
import com.example.demo.Sender.SmsSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceField {

    @Autowired
    private EmailSender emailSender;

    @Autowired
    private SmsSender smsSender;

    public void notifyUser() {

        System.out.println("Field Injection");

        emailSender.send();
        smsSender.send();
    }
}