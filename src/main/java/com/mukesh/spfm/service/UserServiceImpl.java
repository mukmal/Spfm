package com.mukesh.spfm.service;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.*;
import com.mukesh.spfm.entity.User;
import com.mukesh.spfm.exception.DuplicateResourceException;
import com.mukesh.spfm.exception.ResourceNotFoundException;
import com.mukesh.spfm.mapper.UserMapper;
import com.mukesh.spfm.repository.UserRepository;
import com.mukesh.spfm.security.JwtUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import com.mukesh.spfm.exception.BadRequestException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // ================= REGISTER =================
    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new DuplicateResourceException("Mobile no already exists");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        User user = UserMapper.toEntity(request, encodedPassword);
        user.setRole("ROLE_USER");

        User savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);
    }

    // ================= LOGIN =================
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        return LoginResponse.builder()
                .token(token)
                .build();
    }

    // ================= GET PROFILE =================
    @Override
    public ApiResponse<UserProfileResponseDTO> getProfile(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfileResponseDTO response = UserProfileResponseDTO.builder()
                .id(user.getId())
                .name(user.getFullName())   // FIXED
                .email(user.getEmail())
                .role(user.getRole())
                .build();

        return ApiResponse.<UserProfileResponseDTO>builder()
                .success(true)
                .message("Profile fetched successfully")
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ================= UPDATE PROFILE =================
    @Override
    public ApiResponse<UserProfileResponseDTO> updateProfile(
            String name,
            Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        user.setFullName(name);  // FIXED
        userRepository.save(user);

        UserProfileResponseDTO response = UserProfileResponseDTO.builder()
                .id(user.getId())
                .name(user.getFullName())   // FIXED
                .email(user.getEmail())
                .role(user.getRole())
                .build();

        return ApiResponse.<UserProfileResponseDTO>builder()
                .success(true)
                .message("Profile updated successfully")
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ================= CHANGE PASSWORD =================
    @Override
    public ApiResponse<String> changePassword(
            ChangePasswordRequestDTO request,
            Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(
                request.getCurrentPassword(),
                user.getPasswordHash())) {

            throw new RuntimeException("Current password is incorrect");
        }

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Password changed successfully")
                .data("Password updated")
                .timestamp(LocalDateTime.now())
                .build();
    }

  @Override
public void register(RegisterRequestDTO request) {

    if (userRepository.existsByEmail(request.getEmail())) {
        throw new BadRequestException("Email already exists");
    }

    if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
        throw new BadRequestException("Mobile number already exists");
    }

    User user = User.builder()
            .fullName(request.getFullName())
            .email(request.getEmail())
            .mobileNumber(request.getMobileNumber())
            .passwordHash(passwordEncoder.encode(request.getPassword()))
            .role("ROLE_USER")
            .userType("STANDARD")
            .isActive(true)
            .build();

    userRepository.save(user);
}
}