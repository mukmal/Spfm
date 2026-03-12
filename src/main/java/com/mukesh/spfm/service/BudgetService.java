package com.mukesh.spfm.service;

import com.mukesh.spfm.dto.BudgetSummary;
import com.mukesh.spfm.entity.Budget;
import com.mukesh.spfm.repository.BudgetRepository;
import com.mukesh.spfm.repository.ExpenseRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final ExpenseRepository expenseRepository;

    public BudgetService(BudgetRepository budgetRepository,
                         ExpenseRepository expenseRepository) {

        this.budgetRepository = budgetRepository;
        this.expenseRepository = expenseRepository;
    }


public Budget createBudget(Budget budget) {

    Optional<Budget> existingBudget =
            budgetRepository.findByUserIdAndCategoryAndMonthAndYear(
                    budget.getUserId(),
                    budget.getCategory(),
                    budget.getMonth(),
                    budget.getYear()
            );

    if(existingBudget.isPresent()){
        Budget b = existingBudget.get();
        b.setMonthlyLimit(budget.getMonthlyLimit());
        return budgetRepository.save(b);
    }

    return budgetRepository.save(budget);
}


    public List<Budget> getUserBudgets(Long userId) {
        return budgetRepository.findByUserId(userId);
    }

    public List<BudgetSummary> getSummary(Long userId) {

        List<Budget> budgets = budgetRepository.findByUserId(userId);
        List<BudgetSummary> summaryList = new ArrayList<>();

        for (Budget b : budgets) {

            Double spent = expenseRepository
                .sumByUserIdAndCategory(userId, b.getCategory());

            if (spent == null) spent = 0.0;

            BudgetSummary summary = new BudgetSummary(
                    b.getCategory(),
                    b.getMonthlyLimit(),
                    spent
            );

            summaryList.add(summary);
        }

        return summaryList;
    }
}