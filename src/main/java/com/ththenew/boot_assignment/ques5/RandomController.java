package com.ththenew.boot_assignment.ques5;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RandomController {

    @Value("${custom.greeting}")
    private String greeting;

    @GetMapping("/hello")
    public String hello() {
        return "Hello Himanshu + Java :)";
    }

    @GetMapping("/greet")
    public String greet() {
        return greeting;
    }
}
