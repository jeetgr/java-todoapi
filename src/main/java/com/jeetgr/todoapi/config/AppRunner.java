package com.jeetgr.todoapi.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    private final String greetingMessage;

    public AppRunner(String greetingMessage) {
        this.greetingMessage = greetingMessage;
    }

    @Override
    public void run(String... args) {
        System.out.println(">>> " + greetingMessage);
    }
}
