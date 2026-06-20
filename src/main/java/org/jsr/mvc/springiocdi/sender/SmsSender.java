package org.jsr.mvc.springiocdi.sender;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("sms")
public class SmsSender implements Sender{
    @PostConstruct
    public void init() {
        System.out.println("SmsSender Initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Sms Sender destroyed");
    }


    @Override
    public void send(String message) {
        System.out.println("Sms: " + message);
    }
}
