package org.jsr.mvc.springiocdi.service;

import jakarta.annotation.PostConstruct;

import org.jsr.mvc.springiocdi.sender.Sender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final Sender sender;


    public NotificationService(@Qualifier("sms") Sender sender) {
        this.sender = sender;
    }

    @PostConstruct
    public void init() {
        System.out.println(sender.getClass());
    }

    public void notifyUser() {
//        System.out.println("Counter in NotificationService: " + counter);
//
//        emailSender.send("Hello from Spring");
//        smsSender.send("Hello from Spring");
        System.out.println("Hello from notification");
    }
}
