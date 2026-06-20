package org.jsr.mvc.springiocdi.service;

import org.jsr.mvc.springiocdi.sender.Sender;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdEmailService implements Sender {
    @Override
    public void send(String message) {
        System.out.println("PROD EMAIL: " + message);
    }
}
