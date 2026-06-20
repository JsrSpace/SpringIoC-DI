package org.jsr.mvc.springiocdi.config;


import org.jsr.mvc.springiocdi.component.Counter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Counter counterBean() {
        return new Counter();
    }

}
