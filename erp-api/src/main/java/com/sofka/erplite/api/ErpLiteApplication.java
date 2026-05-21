package com.sofka.erplite.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
@SpringBootApplication
@ConfigurationPropertiesScan
public class ErpLiteApplication {
    public static void main(String[] args) {
        SpringApplication.run(ErpLiteApplication.class, args);
    }

}
