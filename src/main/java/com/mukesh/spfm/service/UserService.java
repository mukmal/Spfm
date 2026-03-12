package com.mukesh.spfm.service;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.*;
import org.springframework.security.core.Authentication;

public interface UserService {

    // Existing
    UserResponse registerUser(UserRegistrationRequest request);
    LoginResponse login(LoginRequest request);

    // Add these three 
    ApiResponse<UserProfileResponseDTO> getProfile(Authentication authentication);

    ApiResponse<UserProfileResponseDTO> updateProfile(
            String name,
            Authentication authentication);

    ApiResponse<String> changePassword(
            ChangePasswordRequestDTO request,
            Authentication authentication);

        void register(RegisterRequestDTO request);
}