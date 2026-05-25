package com.sofka.erplite.infrastructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.sofka.erplite")
public class ErpLiteApplication {
    public static void main(String[] args) {
        SpringApplication.run(ErpLiteApplication.class, args);
    }

}
