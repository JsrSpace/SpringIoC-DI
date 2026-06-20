package org.jsr.mvc.springiocdi.sender;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("email")
public class EmailSender implements Sender{

    @PostConstruct
    public void init() {
        System.out.println("EmailSender Initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Email Sender destroyed");
    }


    @Override
    public void send(String message) {
        System.out.println("Email " + message);
    }
}
