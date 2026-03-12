package com.mukesh.spfm.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.math.BigDecimal;

@Data
@Builder
public class ExpenseResponseDTO {

    private Long id;
    private String title;
    private BigDecimal amount;
    private String category;
    private LocalDate date;
}