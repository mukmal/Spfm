package com.mukesh.spfm.controller;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.*;
import com.mukesh.spfm.service.ExpenseService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    // =============================
    // Create Expense
    // =============================
    @PostMapping
    public ApiResponse<ExpenseResponseDTO> addExpense(
            @RequestBody @Valid ExpenseRequestDTO request,
            Authentication authentication) {

        return expenseService.addExpense(request, authentication);
    }

    // =============================
    // Get My Expenses (Pagination + Filters)
    // =============================
    @GetMapping
    public ApiResponse<Page<ExpenseResponseDTO>> getMyExpenses(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {

        return expenseService.getMyExpenses(
                authentication,
                page,
                size,
                category,
                startDate,
                endDate
        );
    }

    // =============================
    // Update Expense
    // =============================
    @PutMapping("/{id}")
    public ApiResponse<ExpenseResponseDTO> updateExpense(
            @PathVariable Long id,
            @RequestBody @Valid ExpenseRequestDTO request,
            Authentication authentication) {

        return expenseService.updateExpense(id, request, authentication);
    }

    // =============================
    // Delete Expense
    // =============================
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteExpense(
            @PathVariable Long id,
            Authentication authentication) {

        return expenseService.deleteExpense(id, authentication);
    }

    // =============================
    // Monthly Summary
    // =============================
    @GetMapping("/monthly-summary")
    public ApiResponse<MonthlySummaryDTO> getMonthlySummary(
            Authentication authentication) {

        return expenseService.getMonthlySummary(authentication);
    }

    // =============================
    // Dashboard Summary
    // =============================
    @GetMapping("/dashboard/summary")
    public ApiResponse<DashboardSummaryDTO> getDashboardSummary(
            Authentication authentication) {

        return expenseService.getDashboardSummary(authentication);
    }

    // =============================
    // Category Breakdown
    // =============================
    @GetMapping("/category-summary")
    public ApiResponse<List<CategoryBreakdownDTO>> getCategorySummary(
            Authentication authentication) {

        return expenseService.getCategorySummary(authentication);
    }

}