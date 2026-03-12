package com.mukesh.spfm.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class MonthlySummaryDTO {

    private Double totalAmount;
    private Long totalTransactions;
    private Map<String, Double> categoryBreakdown;
}