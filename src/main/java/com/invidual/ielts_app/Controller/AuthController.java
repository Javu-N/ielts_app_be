package com.invidual.ielts_app.Controller;

import com.invidual.ielts_app.Api.ApiResponse;
import com.invidual.ielts_app.DTO.User.LoginRequest;
import com.invidual.ielts_app.DTO.User.Register.RegisterRequest;
import com.invidual.ielts_app.Entity.User;
import com.invidual.ielts_app.config.JwtUtil;
import com.invidual.ielts_app.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody RegisterRequest request) {
        String token = authService.register(request);
        return Map.of("token", token);
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, String>> login(@RequestBody LoginRequest request) {
        String token = authService.login(request);
        return new ApiResponse<>(true, "Login successful",Map.of("token", token));
    }
}


