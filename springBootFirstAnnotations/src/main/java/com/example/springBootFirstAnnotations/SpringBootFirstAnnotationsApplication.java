package com.example.springBootFirstAnnotations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootFirstAnnotationsApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringBootFirstAnnotationsApplication.class, args);
        Alien obj = context.getBean(Alien.class);
        obj.code();

	}

}
