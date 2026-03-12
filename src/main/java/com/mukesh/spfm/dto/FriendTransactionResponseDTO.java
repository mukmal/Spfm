package com.mukesh.spfm.dto;

import java.time.LocalDate;

public class FriendTransactionResponseDTO {

    private Long id;
    private String friendName;
    private Double amount;
    private Double paidAmount;
    private String type;
    private LocalDate dueDate;

    // REQUIRED constructor for JPQL
    public FriendTransactionResponseDTO(
            Long id,
            String friendName,
            Double amount,
            Double paidAmount,
            String type,
            LocalDate dueDate
    ) {
        this.id = id;
        this.friendName = friendName;
        this.amount = amount;
        this.paidAmount = paidAmount;
        this.type = type;
        this.dueDate = dueDate;
    }

    public Long getId() {
        return id;
    }

    public String getFriendName() {
        return friendName;
    }

    public Double getAmount() {
        return amount;
    }

    public Double getPaidAmount() {
        return paidAmount;
    }

    public String getType() {
        return type;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}