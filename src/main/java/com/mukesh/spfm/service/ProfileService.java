package com.mukesh.spfm.service;

import com.mukesh.spfm.dto.ChangePasswordDto;
import com.mukesh.spfm.dto.ProfileDto;
import com.mukesh.spfm.entity.User;
import com.mukesh.spfm.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfileService(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // GET PROFILE
    public ProfileDto getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new ProfileDto(
                user.getFullName(),
                user.getEmail(),
                user.getMobileNumber()
        );
    }

    // UPDATE PROFILE
    public ProfileDto updateProfile(String email, ProfileDto dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(dto.getName());
        user.setMobileNumber(dto.getMobile());

        userRepository.save(user);

        return new ProfileDto(
                user.getFullName(),
                user.getEmail(),
                user.getMobileNumber()
        );
    }

    // CHANGE PASSWORD
    public void changePassword(String email, ChangePasswordDto dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // check old password
        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Old password is incorrect");
        }

        // encode new password
        String encodedPassword = passwordEncoder.encode(dto.getNewPassword());

        user.setPasswordHash(encodedPassword);

        userRepository.save(user);
    }
}