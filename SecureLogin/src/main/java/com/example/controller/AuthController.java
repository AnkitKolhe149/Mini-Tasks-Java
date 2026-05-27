package com.example.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AuthRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        user.setPassword(
                encoder.encode(user.getPassword())
        );

        repo.save(user);

        return "User Registered";
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest request) {

        User user = repo.findByUsername(request.getUsername())
                .orElseThrow();

        if (encoder.matches(request.getPassword(), user.getPassword())) {

            String token = JwtUtil.generateToken(user.getUsername());

            Map<String, String> response = new HashMap<>();

            response.put("token", token);

            return response;
        }

        throw new RuntimeException("Invalid Password");
    }
}