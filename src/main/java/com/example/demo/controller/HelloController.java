package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Привет, Spring Boot!";
    }

    @GetMapping("/goodbye")
    public String sayGoodbye() {
        return "До свидания, Spring Boot!";
    }

    @GetMapping("/greet")
    public String greet(@RequestParam("name") String name) {
        return "Привет, " + name + "!";
    }

    @GetMapping("/info")
    public String info(@RequestParam("name") String name, @RequestParam("age") int age) {
        return "Привет пользователь: " + name + "! Ваш возраст: " + age + "!";
    }
}
