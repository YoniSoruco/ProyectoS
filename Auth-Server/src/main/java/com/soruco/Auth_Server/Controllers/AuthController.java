package com.soruco.Auth_Server.Controllers;

import com.soruco.Auth_Server.DTOs.Request.LoginRequest;
import com.soruco.Auth_Server.DTOs.Request.UserRegistrationRequest;
import com.soruco.Auth_Server.DTOs.Response.LoginResponse;
import com.soruco.Auth_Server.DTOs.Response.UserResponse;
import com.soruco.Auth_Server.Services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRegistrationRequest userRegistrationRequest){
        UserResponse userResponse = authService.register(userRegistrationRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse = authService.login(loginRequest);
        return ResponseEntity.ok(loginResponse);
    }
}
