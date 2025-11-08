package org.example;

import org.springframework.stereotype.Component;

@Component

public class Laptop {
//    Desktop desktop = new Desktop();
    Desktop desktop = new Desktop();
    public Laptop(){
        System.out.println("object created");
    }
    public void compile(){
        System.out.println("compiling...");
        desktop.run();
    }
}
