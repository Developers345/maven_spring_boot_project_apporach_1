package com.boot.init;

import com.boot.init.beans.Motor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BootInitApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(BootInitApplication.class,args);
        Motor motor = context.getBean("motor", Motor.class);

        System.out.println(motor);
    }
}
/*
@Configuration
@@ComponentScan(basePackages = {"com.boot.init.*"})
@PropertySource("classpath:application.properties")
public class JavConfig{}

-> Instead of writing javaconfig class spring boot test class(BootInitApplication) acts as a java configuration class so no need to write seperate java configuration class.

@SpringBootApplication
----------------------
-> @SpringBootApplication internally enables the below three annotations
1. @Configuration
2. @ComponentScan(basePackages = {"com.boot.init.*"})
3.@EnableAutoConfiguration

-> Here you need to create the classes under base package itself so Spring boot scans automatically and application.properties is load automatically without using @PropertySource Annotation.
 */