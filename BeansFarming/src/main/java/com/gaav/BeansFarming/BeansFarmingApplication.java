package com.gaav.BeansFarming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class BeansFarmingApplication {

	public static void main(String[] args) {
		// Here we just understand a bit better how beans are generated through classes with @Config tags containing
		// @Bean tagged "objects" or methods

		SpringApplication.run(BeansFarmingApplication.class, args);
		var context = new AnnotationConfigApplicationContext(BeansFarmingApplication.class);
		System.out.println(context.getBean("maxBeansAmount"));
		System.out.println(context.getBean("environment"));
		System.out.println(context.getBean("beautifulBean").toString());
		System.out.println(context.getBean("oldBean").toString());
	}

}
