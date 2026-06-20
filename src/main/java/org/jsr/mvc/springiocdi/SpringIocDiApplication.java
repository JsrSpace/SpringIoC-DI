package org.jsr.mvc.springiocdi;

import org.jsr.mvc.springiocdi.component.Counter;
import org.jsr.mvc.springiocdi.config.NotificationConfig;
import org.jsr.mvc.springiocdi.service.EmailService;
import org.jsr.mvc.springiocdi.service.NotificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringIocDiApplication implements CommandLineRunner {

    private final NotificationService notificationService;
    private final Counter counter;
    private final EmailService service;
//    private final NotificationConfig config;


    public SpringIocDiApplication(NotificationService notificationService, Counter counter, NotificationConfig config, EmailService service) {
        this.notificationService = notificationService;
        this.counter = counter;
//        this.config = config;
        this.service = service;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringIocDiApplication.class, args);

    }


    @Override
    public void run(String... args) throws Exception {
//        System.out.println("Counter in Application: " + counter);
//        service.send();
//        config.printConfig();
        notificationService.notifyUser();
    }
}
