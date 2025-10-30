package com.example.demodeploy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(
        basePackages = {"com.example"}
)
public class DemoDeployApplication {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        SpringApplication.run(DemoDeployApplication.class, args);
    }

}
