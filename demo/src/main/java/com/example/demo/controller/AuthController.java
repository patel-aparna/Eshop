package com.example.demo.controller;

import com.example.demo.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestParam String username) {

        return jwtUtil.generateToken(username);
    }
    @GetMapping("/login")
    public String login1(@RequestParam String username) {
        return jwtUtil.generateToken(username);
    }
}