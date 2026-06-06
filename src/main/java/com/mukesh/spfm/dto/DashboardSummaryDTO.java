package com.mukesh.spfm.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class DashboardSummaryDTO {

    private BigDecimal totalToday;
    private BigDecimal totalThisMonth;
    private BigDecimal totalBalance;
    private List<CategoryBreakdownDTO> categoryBreakdown;
    private List<DailyTrendDTO> dailyTrend;
}