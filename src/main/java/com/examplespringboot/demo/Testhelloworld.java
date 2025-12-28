package com.examplespringboot.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Testhelloworld {

    @GetMapping("/hello")
    public String hello() {
        return " I will to try spring boot";
    }
}
