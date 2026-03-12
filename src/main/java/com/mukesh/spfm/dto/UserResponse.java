package com.mukesh.spfm.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String mobileNumber;
    private String userType;
    private String monthlyIncomeRange;
    private String financialGoal;
}