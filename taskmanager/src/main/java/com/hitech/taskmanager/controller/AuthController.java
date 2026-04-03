package com.hitech.taskmanager.controller;

import com.hitech.taskmanager.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Login and Token generation")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Generate Token", description = "Enter any username to receive a JWT")
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username) {
        return ResponseEntity.ok(jwtUtil.generateToken(username));
    }
}