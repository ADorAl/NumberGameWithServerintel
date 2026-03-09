package com.example.numbergame.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public String test(HttpServletRequest request) {

        String userId = (String) request.getAttribute("userId");

        return "Hello " + userId;
    }
}