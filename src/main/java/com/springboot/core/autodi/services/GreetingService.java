package com.springboot.core.autodi.services;

public interface GreetingService {

    default String sayHello() {
        return "Hello from Spring Boot!";
    }

    String sayGreeting(String greeting);
}
