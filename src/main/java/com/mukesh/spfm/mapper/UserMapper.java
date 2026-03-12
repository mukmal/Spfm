package com.mukesh.spfm.mapper;

import com.mukesh.spfm.dto.UserRegistrationRequest;
import com.mukesh.spfm.dto.UserResponse;
import com.mukesh.spfm.entity.User;

public class UserMapper {

    public static User toEntity(UserRegistrationRequest request, String encodedPassword) {
        return User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .passwordHash(encodedPassword)
                .userType(request.getUserType())
                .monthlyIncomeRange(request.getMonthlyIncomeRange())
                .financialGoal(request.getFinancialGoal())
                .isActive(true)
                .build();
    }

    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobileNumber(user.getMobileNumber())
                .userType(user.getUserType())
                .monthlyIncomeRange(user.getMonthlyIncomeRange())
                .financialGoal(user.getFinancialGoal())
                .build();
    }
}