package com.mukesh.spfm.service;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.*;
import com.mukesh.spfm.entity.Category;
import com.mukesh.spfm.entity.Expense;
import com.mukesh.spfm.entity.User;
import com.mukesh.spfm.repository.CategoryRepository;
import com.mukesh.spfm.repository.ExpenseRepository;
import com.mukesh.spfm.repository.UserRepository;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    // ================= CREATE =================
    @Override
    public ApiResponse<ExpenseResponseDTO> addExpense(
            ExpenseRequestDTO request,
            Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Category category = categoryRepository
                .findByNameIgnoreCase(request.getCategory())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Expense expense = Expense.builder()
                .title(request.getTitle())
                .amount(request.getAmount())
                .date(request.getDate())
                .category(category)
                .user(user)
                .build();

        Expense saved = expenseRepository.save(expense);

        return buildExpenseResponse(saved, "Expense created successfully");
    }

    // ================= GET WITH PAGINATION + FILTER =================
    @Override
    public ApiResponse<Page<ExpenseResponseDTO>> getMyExpenses(
            Authentication authentication,
            int page,
            int size,
            String categoryName,
            LocalDate startDate,
            LocalDate endDate) {

        String email = authentication.getName();

        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());

        Specification<Expense> specification = (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("user").get("email"), email));

            if (categoryName != null && !categoryName.isEmpty()) {
                predicates.add(cb.equal(root.get("category").get("name"), categoryName));
            }

            if (startDate != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("date"), startDate));
            }

            if (endDate != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("date"), endDate));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<Expense> expensePage = expenseRepository.findAll(specification, pageable);

        Page<ExpenseResponseDTO> dtoPage = expensePage.map(this::convertToDTO);

        return ApiResponse.<Page<ExpenseResponseDTO>>builder()
                .success(true)
                .message("Expenses fetched successfully")
                .data(dtoPage)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ================= UPDATE =================
    @Override
    public ApiResponse<ExpenseResponseDTO> updateExpense(
            Long id,
            ExpenseRequestDTO request,
            Authentication authentication) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        validateOwnershipOrAdmin(expense, authentication);

        Category category = categoryRepository
                .findByNameIgnoreCase(request.getCategory())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setCategory(category);

        Expense updated = expenseRepository.save(expense);

        return buildExpenseResponse(updated, "Expense updated successfully");
    }

    // ================= DELETE =================
    @Override
    public ApiResponse<String> deleteExpense(Long id, Authentication authentication) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        validateOwnershipOrAdmin(expense, authentication);

        expenseRepository.delete(expense);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Expense deleted successfully")
                .data("Deleted expense ID: " + id)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ================= MONTHLY ANALYTICS =================
    @Override
    public ApiResponse<MonthlySummaryDTO> getMonthlySummary(Authentication authentication) {

        String email = authentication.getName();

        LocalDate now = LocalDate.now();
        int month = now.getMonthValue();
        int year = now.getYear();

        Double total = expenseRepository.getTotalMonthlyExpense(email, month, year);
        Long count = expenseRepository.getMonthlyTransactionCount(email, month, year);

        List<Object[]> results =
                expenseRepository.getMonthlyCategorySummary(email, month, year);

        Map<String, Double> categoryMap = new HashMap<>();

        for (Object[] row : results) {

            Category category = (Category) row[0];

            BigDecimal amount = (BigDecimal) row[1];

            categoryMap.put(category.getName(), amount.doubleValue());
        }

        MonthlySummaryDTO summary = MonthlySummaryDTO.builder()
                .totalAmount(total != null ? total : 0.0)
                .totalTransactions(count != null ? count : 0L)
                .categoryBreakdown(categoryMap)
                .build();

        return ApiResponse.<MonthlySummaryDTO>builder()
                .success(true)
                .message("Monthly summary generated")
                .data(summary)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ================= DASHBOARD =================
    @Override
    public ApiResponse<DashboardSummaryDTO> getDashboardSummary(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDate today = LocalDate.now();
        YearMonth currentMonth = YearMonth.now();

        BigDecimal totalToday = expenseRepository.getTotalByDate(email, today);

        BigDecimal totalThisMonth =
                expenseRepository.getTotalByMonth(
                        email,
                        currentMonth.getMonthValue(),
                        currentMonth.getYear());

        List<CategoryBreakdownDTO> categoryBreakdown =
                expenseRepository.getCategoryBreakdown(email);

        List<DailyTrendDTO> dailyTrend =
                expenseRepository.getDailyTrend(email);

        DashboardSummaryDTO summary = DashboardSummaryDTO.builder()
                .totalToday(totalToday)
                .totalThisMonth(totalThisMonth)
                .totalBalance(user.getTotalBalance())
                .categoryBreakdown(categoryBreakdown)
                .dailyTrend(dailyTrend)
                .build();

        return ApiResponse.<DashboardSummaryDTO>builder()
                .success(true)
                .message("Dashboard summary fetched successfully")
                .data(summary)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ================= CATEGORY SUMMARY =================
    @Override
    public ApiResponse<List<CategoryBreakdownDTO>> getCategorySummary(Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Object[]> results = expenseRepository.getCategorySummary(user);

        List<CategoryBreakdownDTO> summary = results.stream()
                .map(r -> {

                    Category category = (Category) r[0];
                    BigDecimal totalAmount = (BigDecimal) r[1];

                    return new CategoryBreakdownDTO(
        category.getName(),
        totalAmount
);
                }).toList();

        return ApiResponse.success(summary, "Category summary fetched");
    }

    // ================= HELPER METHODS =================

    private ExpenseResponseDTO convertToDTO(Expense expense) {
        return ExpenseResponseDTO.builder()
                .id(expense.getId())
                .title(expense.getTitle())
                .amount(expense.getAmount())
                .category(expense.getCategory().getName())
                .date(expense.getDate())
                .build();
    }

    private ApiResponse<ExpenseResponseDTO> buildExpenseResponse(
            Expense expense, String message) {

        return ApiResponse.<ExpenseResponseDTO>builder()
                .success(true)
                .message(message)
                .data(convertToDTO(expense))
                .timestamp(LocalDateTime.now())
                .build();
    }

    private void validateOwnershipOrAdmin(
            Expense expense,
            Authentication authentication) {

        String email = authentication.getName();

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !expense.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException(
                    "You are not allowed to modify this expense");
        }
    }
}
