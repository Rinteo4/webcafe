package com.example.webcafe.controller;

import com.example.webcafe.entity.User;
import com.example.webcafe.service.AuthService;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    public final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return authService.login(user);
    }

    @GetMapping("/users")
    public Optional<User> getUserByUsername(@RequestParam String username) {
        return authService.getUserByUsername(username);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        authService.deleteUser(id);
    }

}