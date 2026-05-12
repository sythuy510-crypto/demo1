package com.example.demo;

import com.example.demo.Service.NotificationServiceConstructor;
import com.example.demo.Service.NotificationServiceField;
import com.example.demo.Service.NotificationServiceSetter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    private NotificationServiceConstructor constructorService;

    @Autowired
    private NotificationServiceSetter setterService;

    @Autowired
    private NotificationServiceField fieldService;

    public static void main(String[] args) {

        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {

        constructorService.notifyUser();

        System.out.println();

        setterService.notifyUser();

        System.out.println();

        fieldService.notifyUser();
    }
}