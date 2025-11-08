package org.example.config;

import org.example.Desktop;
import org.example.Laptop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
    @Bean(name = "myLaptop") //default will be className
//    @Scope("prototype")  // this is for separate bean creation;
    public Laptop laptop(){
        return  new Laptop();    //spring will manage the entire thing. No need to create and manage object
    }

    @Bean
    public Desktop desktop(){
        return new Desktop();
    }
}
