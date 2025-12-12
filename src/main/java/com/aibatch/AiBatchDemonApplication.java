package com.aibatch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiBatchDemonApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(AiBatchDemonApplication.class, args);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @org.springframework.context.annotation.Bean
    public org.springframework.boot.CommandLineRunner commandLineRunner() {
        return args -> System.out.println("AI Batch Demon Application Started Successfully!");
    }
}

