package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {

        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//        Alien obj = (Alien) context.getBean("alien"); // "alien" is an id of Bean
        Alien obj =  context.getBean("alien",Alien.class); // "alien" is an id of Bean
        obj.code();
        //setter injection
        System.out.println(obj.getAge());
    }
}
