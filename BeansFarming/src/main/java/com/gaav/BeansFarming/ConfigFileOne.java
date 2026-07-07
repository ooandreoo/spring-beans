package com.gaav.BeansFarming;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigFileOne {

    @Bean
    CariocaBean beautifulBean() {
        CariocaBean cb = new CariocaBean();
        cb.setSize("Small");
        cb.setTaste("Tasty");
        cb.setSafeToEat(Boolean.TRUE);
        return cb;
    }

    @Bean
    CariocaBean oldBean() {
        CariocaBean cb = new CariocaBean();
        cb.setSize("Big");
        cb.setTaste("Funny");
        cb.setSafeToEat(Boolean.FALSE);
        return cb;
    }

    @Bean
    String environment() {
        return "PRODUCTION";
    }

    @Bean
    Integer maxBeansAmount() {
        return 2;
    }



}
