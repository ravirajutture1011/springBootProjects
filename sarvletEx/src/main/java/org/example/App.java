package org.example;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import java.io.File;

public class App {
    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(9090);

        // Important: context path must start with "/"
        Context context = tomcat.addContext("/HelloServlet", new File(".").getAbsolutePath());

        Tomcat.addServlet(context, "HelloServlet", new HelloServlet());
        context.addServletMappingDecoded("/hello", "HelloServlet");

        tomcat.start();
        System.out.println("✅ Server started at http://localhost:8080/HelloServlet/hello");
        tomcat.getServer().await();
    }
}
