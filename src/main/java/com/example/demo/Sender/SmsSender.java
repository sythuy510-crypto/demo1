package com.example.demo.Sender;

import org.springframework.stereotype.Component;

@Component
public class SmsSender {

    public void send() {

        System.out.println("Send sms");
    }
}