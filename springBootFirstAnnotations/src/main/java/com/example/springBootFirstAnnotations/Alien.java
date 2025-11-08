package com.example.springBootFirstAnnotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    @Autowired
    private Computer com;
    public  void code(){
        System.out.println("coding in Alien ...");
        com.compile();
    }
}
