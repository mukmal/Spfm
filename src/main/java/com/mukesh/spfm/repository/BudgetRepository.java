package com.mukesh.spfm.repository;

import com.mukesh.spfm.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface BudgetRepository extends JpaRepository<Budget, Long> {

    List<Budget> findByUserId(Long userId);

    Budget findByUserIdAndCategory(Long userId, String category);


Optional<Budget> findByUserIdAndCategoryAndMonthAndYear(
        Long userId,
        String category,
        int month,
        int year
);
}