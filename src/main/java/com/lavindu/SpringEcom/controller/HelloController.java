package com.lavindu.SpringEcom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String greet() {
        return "hello"; // This will resolve to a view named "hello.html" in the templates directory
    }
}
