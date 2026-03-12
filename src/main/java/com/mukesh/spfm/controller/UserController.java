package com.mukesh.spfm.controller;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.*;
import com.mukesh.spfm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ApiResponse<UserProfileResponseDTO> getProfile(
            Authentication authentication) {

        return userService.getProfile(authentication);
    }

    @PutMapping("/profile")
    public ApiResponse<UserProfileResponseDTO> updateProfile(
            @RequestParam String name,
            Authentication authentication) {

        return userService.updateProfile(name, authentication);
    }

    @PutMapping("/change-password")
    public ApiResponse<String> changePassword(
            @Valid @RequestBody ChangePasswordRequestDTO request,
            Authentication authentication) {

        return userService.changePassword(request, authentication);
    }
}