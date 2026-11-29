package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/hello")
    public String hello()
    {
        return "Hello Ashu World";
    }

    @GetMapping("/hey")
    public String hey()
    {
        return "Hey World";
    }

    @GetMapping("/hi")
    public String hi()
    {
        return "Hi World";
    }
}
