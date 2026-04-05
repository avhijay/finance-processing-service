package com.zorvyn.finance.processing.controller;


import com.zorvyn.finance.processing.dto.AuthResponse;
import com.zorvyn.finance.processing.dto.LoginRequest;
import com.zorvyn.finance.processing.dto.RegisterRequest;
import com.zorvyn.finance.processing.dto.UserResponse;
import com.zorvyn.finance.processing.service.AuthService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService= authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse>register(@RequestBody @Valid RegisterRequest request){
        log.info("Request received : register user");
       UserResponse response= authService.register(request);

        URI location = URI.create("/api/auth/"+response.id());
        return ResponseEntity.created(location).body(response);

    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse>login(@RequestBody @Valid LoginRequest request){
        log.info("Request received :  user login");
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }


}
