package com.example.demo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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

    @PostMapping("/debit")
    public String debit()
    {
        return "money deducted";
    }

    @GetMapping("/csrf")
    public CsrfToken csrfToken(HttpServletRequest request)
    {
        return (CsrfToken) request.getAttribute(CsrfToken.class.getName());
    }
}
