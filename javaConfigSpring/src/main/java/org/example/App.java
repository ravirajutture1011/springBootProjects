package org.example;

import org.example.config.AppConfig;
import org.example.config.AppConfigAnnotate;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        Laptop obj1 = context.getBean("myLaptop", Laptop.class);
//        obj1.compile();

//        Laptop obj2 = context.getBean("myLaptop", Laptop.class);
//        obj2.compile();

        // -----------------------------------------------------------------------
        // using spring annotations
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfigAnnotate.class);
        Laptop obj1 = context.getBean("myLaptop", Laptop.class);
        obj1.compile();
    }
}
