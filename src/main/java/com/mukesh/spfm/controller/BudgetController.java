package com.mukesh.spfm.controller;

import com.mukesh.spfm.entity.Budget;
import com.mukesh.spfm.service.BudgetService;
import org.springframework.web.bind.annotation.*;
import com.mukesh.spfm.dto.BudgetSummary;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public Budget createBudget(@RequestBody Budget budget) {
        return budgetService.createBudget(budget);
    }

    @GetMapping("/{userId}")
    public List<Budget> getBudgets(@PathVariable Long userId) {
        return budgetService.getUserBudgets(userId);
    }

    @GetMapping("/summary/{userId}")
    public List<BudgetSummary> getSummary(@PathVariable Long userId) {
        return budgetService.getSummary(userId);
    
}

}