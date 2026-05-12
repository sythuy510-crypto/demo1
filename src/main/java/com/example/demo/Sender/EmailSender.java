package com.example.demo.Sender;

import org.springframework.stereotype.Component;

@Component
public class EmailSender {

    public void send() {

        System.out.println("Send email");
    }
}