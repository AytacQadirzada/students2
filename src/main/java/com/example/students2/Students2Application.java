package com.example.students2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class Students2Application {

    public static void main(String[] args) {
        SpringApplication.run(Students2Application.class, args);
    }

}
