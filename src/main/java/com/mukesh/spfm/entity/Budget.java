package com.mukesh.spfm.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "budgets")
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String category;

    private Double monthlyLimit;

    private Integer month;   
    private Integer year;

    private LocalDateTime createdAt = LocalDateTime.now(); 
}