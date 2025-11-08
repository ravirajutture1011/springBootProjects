package com.example.SpringBootRESTUsingJPA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
public class SpringBootRestUsingJpaApplication {

	public static void main(String[] args) {

        SpringApplication.run(SpringBootRestUsingJpaApplication.class, args);
        System.out.println("Backend started...");
	}

}
