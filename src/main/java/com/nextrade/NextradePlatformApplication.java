package com.nextrade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class NextradePlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(NextradePlatformApplication.class, args);
    }
}