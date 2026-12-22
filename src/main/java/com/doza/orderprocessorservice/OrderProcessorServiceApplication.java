package com.doza.orderprocessorservice;

import com.doza.orderprocessorservice.config.OrderProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(OrderProperties.class)
public class OrderProcessorServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderProcessorServiceApplication.class, args);
    }

}
