package com.mukesh.spfm.controller;

import com.mukesh.spfm.dto.AddBalanceDto;
import com.mukesh.spfm.dto.ChangePasswordDto;
import com.mukesh.spfm.dto.ProfileDto;
import com.mukesh.spfm.service.ProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    // GET PROFILE
    @GetMapping
    public ProfileDto getProfile(Authentication authentication) {

        String email = authentication.getName();

        return profileService.getProfile(email);
    }

    // UPDATE PROFILE
    @PutMapping
    public ProfileDto updateProfile(@RequestBody ProfileDto dto,
                                    Authentication authentication) {

        String email = authentication.getName();

        return profileService.updateProfile(email, dto);
    }

    // CHANGE PASSWORD
    @PostMapping("/change-password")
    public String changePassword(@RequestBody ChangePasswordDto dto,
                                 Authentication authentication) {

        String email = authentication.getName();

        profileService.changePassword(email, dto);

        return "Password changed successfully";
    }

    // ADD BALANCE
    @PostMapping("/add-balance")
    public BigDecimal addBalance(@RequestBody AddBalanceDto dto,
                                  Authentication authentication) {

        String email = authentication.getName();

        return profileService.addBalance(email, dto);
    }
}