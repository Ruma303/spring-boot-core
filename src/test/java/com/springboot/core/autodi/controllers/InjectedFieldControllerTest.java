package com.springboot.core.autodi.controllers;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InjectedFieldControllerTest {

    @Autowired
    InjectedFieldController controller;

    @Test
    void testSayHello() {
        assertThat(controller.sayHello()).isEqualTo("Hello from Spring Boot!");
    }
}