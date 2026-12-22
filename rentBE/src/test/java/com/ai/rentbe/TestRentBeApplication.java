package com.ai.rentbe;

import org.springframework.boot.SpringApplication;

public class TestRentBeApplication {

    public static void main(String[] args) {
        SpringApplication.from(RentBeApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
