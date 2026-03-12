package com.mukesh.spfm.dto;

public class BudgetSummary {

    private String category;
    private Double limit;
    private Double spent;
    private Double remaining;
    private Double percentage;

    public BudgetSummary() {}

    public BudgetSummary(String category, Double limit, Double spent) {
        this.category = category;
        this.limit = limit;
        this.spent = spent;
        this.remaining = limit - spent;
        this.percentage = (spent / limit) * 100;
    }

    public String getCategory() {
        return category;
    }

    public Double getLimit() {
        return limit;
    }

    public Double getSpent() {
        return spent;
    }

    public Double getRemaining() {
        return remaining;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setLimit(Double limit) {
        this.limit = limit;
    }

    public void setSpent(Double spent) {
        this.spent = spent;
    }
}