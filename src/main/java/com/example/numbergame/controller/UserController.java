package com.example.numbergame.controller;

import com.example.numbergame.dto.JwtResponse; // 🔹 추가
import com.example.numbergame.dto.UserLoginRequest;
import com.example.numbergame.dto.UserSignupRequest;
import com.example.numbergame.entity.User;
import com.example.numbergame.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public User signup(@RequestBody UserSignupRequest request) {
        return userService.signup(request.getId(), request.getPassword());
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody UserLoginRequest request) {
        String token = userService.login(request.getId(), request.getPassword());
        JwtResponse response = new JwtResponse();
        response.setToken(token);
        return response;
    }
}