package com.doza.orderprocessorservice;

import org.springframework.boot.SpringApplication;

public class TestOrderProcessorServiceApplication {

    public static void main(String[] args) {
        SpringApplication.from(OrderProcessorServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
