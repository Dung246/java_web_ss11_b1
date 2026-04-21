package com.example.java_web_ss11_b1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaWebSs11B1Application{

    public static void main(String[] args) {
        SpringApplication.run(JavaWebSs11B1Application.class, args);

        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}