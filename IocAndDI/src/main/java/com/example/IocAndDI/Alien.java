package com.example.IocAndDI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    @Autowired
    Laptop laptop;
    public void code(){
//        System.out.println("coding....");   this is for direct component
        laptop.compile();
    }
}
