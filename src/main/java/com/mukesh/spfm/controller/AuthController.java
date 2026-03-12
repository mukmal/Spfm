package com.mukesh.spfm.controller;

import com.mukesh.spfm.dto.LoginRequest;
import com.mukesh.spfm.dto.LoginResponse;
import com.mukesh.spfm.dto.RegisterRequestDTO;
import com.mukesh.spfm.dto.UserRegistrationRequest;
import com.mukesh.spfm.dto.UserResponse;
import com.mukesh.spfm.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.mukesh.spfm.common.ApiResponse;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(userService.login(request));
    }

    @PostMapping("/register")
public ApiResponse<String> register(
        @Valid @RequestBody RegisterRequestDTO request) {

    userService.register(request);

    return ApiResponse.<String>builder()
            .success(true)
            .message("User registered successfully")
            .data("Success")
            .timestamp(LocalDateTime.now())
            .build();
}
}