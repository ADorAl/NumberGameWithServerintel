package com.example.numbergame.service;

import com.example.numbergame.entity.User;
import com.example.numbergame.repository.UserRepository;
import com.example.numbergame.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User signup(String id, String password) {

        User user = new User();
        user.setId(id);
        user.setPassword(password);

        return userRepository.save(user);
    }

    public String login(String id, String password) {

        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        if (!user.getPassword().equals(password)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong password");
        }

        return JwtUtil.generateToken(id);
    }
}