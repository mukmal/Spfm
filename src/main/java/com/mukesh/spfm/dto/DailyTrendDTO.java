package com.mukesh.spfm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class DailyTrendDTO {
    private LocalDate date;
    private BigDecimal total;
}