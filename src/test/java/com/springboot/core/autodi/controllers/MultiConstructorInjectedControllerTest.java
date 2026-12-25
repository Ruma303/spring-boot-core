package com.springboot.core.autodi.controllers;

import com.springboot.core.autodi.services.GreetingService;
import com.springboot.core.autodi.services.GreetingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MultiConstructorInjectedControllerTest {

    private MultiConstructorInjectedController controller;

    @BeforeEach
    void setUp() {
        GreetingService greetingService = new GreetingServiceImpl();
        controller = new MultiConstructorInjectedController(
                greetingService,
                "Hello from the second constructor"
        );
    }

    @Test
    void testSayHello() {
        assertThat(controller.sayHello()).isEqualTo("Hello from Spring Boot!");
    }

    @Test
    void testSayGreeting() {
        assertThat(controller.sayGreeting("Ciao")).isEqualTo("Ciao");
    }

    @Test
    void testSayGreetingWithMessage() {
        assertThat(controller.sayGreetingWithMessage()).isEqualTo("Hello from the second constructor");
    }
}