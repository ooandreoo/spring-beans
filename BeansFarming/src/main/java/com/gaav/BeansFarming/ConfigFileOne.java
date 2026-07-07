package com.gaav.BeansFarming;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigFileOne {

    @Bean("beauty")
    CariocaBean beautifulBean() {
        CariocaBean cb = new CariocaBean();
        cb.setSize("Small");
        cb.setTaste("Tasty");
        cb.setSafeToEat(Boolean.TRUE);
        return cb;
    }

    @Bean(name = "geezer")
    CariocaBean oldBean() {
        CariocaBean cb = new CariocaBean();
        cb.setSize("Big");
        cb.setTaste("Funny");
        cb.setSafeToEat(Boolean.FALSE);
        return cb;
    }

    @Bean(value = "env")
    String environment() {
        return "PRODUCTION";
    }

    @Bean
    Integer maxBeansAmount() {
        return 2;
    }



}
