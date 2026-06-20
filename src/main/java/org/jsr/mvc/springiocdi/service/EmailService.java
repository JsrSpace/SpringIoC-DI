package org.jsr.mvc.springiocdi.service;

import org.jsr.mvc.springiocdi.config.MailProperties;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final MailProperties mailProperties;

    public EmailService(MailProperties mailProperties) {
        this.mailProperties = mailProperties;
    }

//    public void send() {
//        System.out.println(mailProperties.getHost());
//        System.out.println(mailProperties.getPort());
//    }
}
