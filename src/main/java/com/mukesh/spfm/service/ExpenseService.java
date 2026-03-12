package com.mukesh.spfm.service;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.*;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import java.util.List;

public interface ExpenseService {

    ApiResponse<ExpenseResponseDTO> addExpense(
            ExpenseRequestDTO request,
            Authentication authentication);

    ApiResponse<ExpenseResponseDTO> updateExpense(
            Long id,
            ExpenseRequestDTO request,
            Authentication authentication);

    ApiResponse<String> deleteExpense(
            Long id,
            Authentication authentication);

    ApiResponse<MonthlySummaryDTO> getMonthlySummary(
            Authentication authentication);

    ApiResponse<Page<ExpenseResponseDTO>> getMyExpenses(
        Authentication authentication,
        int page,
        int size,
        String category,
        LocalDate startDate,
        LocalDate endDate);

        ApiResponse<DashboardSummaryDTO> getDashboardSummary(Authentication authentication);

        ApiResponse<List<CategoryBreakdownDTO>> getCategorySummary(Authentication authentication);
}