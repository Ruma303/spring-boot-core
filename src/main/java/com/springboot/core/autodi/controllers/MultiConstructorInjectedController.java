package com.springboot.core.autodi.controllers;

import com.springboot.core.autodi.services.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;

// ! Versione didattica, da rifattorizzare (vedere sotto)
@Controller
class MultiConstructorInjectedControllerNonConsigliato {

    private final GreetingService greetingService;

    @Value("${greeting.message}")
    private String message;

    @Autowired // Costruttore scelto da Spring
    public MultiConstructorInjectedControllerNonConsigliato(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    // Ignorato da Spring, utilizzabile solo con "new"
    public MultiConstructorInjectedControllerNonConsigliato(GreetingService greetingService, String message) {
        this.greetingService = greetingService;
        this.message = message;
    }

    public String sayHello() {
        return greetingService.sayHello();
    }

    public String sayGreeting(String greeting) {
        return greetingService.sayGreeting(greeting);
    }

    public String sayGreetingWithMessage() {
        return message;
    }
}

// * Versione rifattorizzata con singolo costruttore

@Controller
public class MultiConstructorInjectedController {

    private final GreetingService greetingService;
    private final String message;

    public MultiConstructorInjectedController(
            GreetingService greetingService,
            @Value("${greeting.message}") String message
    ) {
        this.greetingService = greetingService;
        this.message = message;
    }

    public String sayHello() {
        return greetingService.sayHello();
    }

    public String sayGreeting(String greeting) {
        return greetingService.sayGreeting(greeting);
    }

    public String sayGreetingWithMessage() {
        return message;
    }
}