package com.kevin.home.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kevin.home.service.UserDetailsServiceImpl;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserDetailsServiceImpl userService;

    @GetMapping("/login")
    public ResponseEntity<?> login(@RequestParam String login, @RequestParam String password) {
        System.out.println("xxxxxx");
//        if (authenticated) {
            return ResponseEntity.ok("Login successful");
//        } else {
//            return ResponseEntity.status(401).body("Invalid credentials");
//        }
    }
}
