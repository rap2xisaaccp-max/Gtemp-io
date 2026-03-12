package com.example.gtemp.controller;

import com.example.gtemp.model.LoginRequest;
import com.example.gtemp.model.User;
import com.example.gtemp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        Optional<User> user = userRepository.findByUsername(request.getUsername());

        if (user.isPresent() && user.get().getPassword().equals(request.getPassword())) {
            return "Login successful";
        }

        return "Invalid username or password";
    }

    @PostMapping("/register")
    public String register(@RequestBody User newUser) {
        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            return "Username already exists";
        }
        userRepository.save(newUser); // Saves to 'users' table in Supabase
        return "User registered successfully";
    }
}