package com.mukesh.spfm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "friend_transactions")
public class FriendTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long friendId;

    private Double amount;

    private Double paidAmount;

    private String type;

    private LocalDate dueDate;
}