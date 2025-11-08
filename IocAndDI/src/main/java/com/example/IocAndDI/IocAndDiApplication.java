package com.example.IocAndDI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class IocAndDiApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(IocAndDiApplication.class, args);

        Alien obj = context.getBean(Alien.class);
        obj.code();
	}

}
