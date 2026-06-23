package com.example.marketplace.controller;

import com.example.marketplace.dto.LogInRequest;
import com.example.marketplace.dto.RegisterRequest;
import com.example.marketplace.entity.User;
import com.example.marketplace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setBirthday(request.getBirthday());

        return userService.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody LogInRequest request) {

        return userService.login(
                request.getUsernameOrEmail(),
                request.getPassword()
        );
    }
}