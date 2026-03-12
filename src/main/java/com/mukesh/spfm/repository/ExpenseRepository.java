package com.mukesh.spfm.repository;

import com.mukesh.spfm.dto.CategoryBreakdownDTO;
import com.mukesh.spfm.dto.DailyTrendDTO;
import com.mukesh.spfm.entity.Expense;
import com.mukesh.spfm.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ExpenseRepository
        extends JpaRepository<Expense, Long>,
                JpaSpecificationExecutor<Expense> {

    // Pagination by user
    Page<Expense> findByUserEmail(String email, Pageable pageable);

    // Get all expenses by user
    List<Expense> findByUser(User user);

    // Monthly Category Summary
    @Query("""
       SELECT e.category, SUM(e.amount)
       FROM Expense e
       WHERE e.user.email = :email
       AND MONTH(e.date) = :month
       AND YEAR(e.date) = :year
       GROUP BY e.category
       """)
    List<Object[]> getMonthlyCategorySummary(
            @Param("email") String email,
            @Param("month") int month,
            @Param("year") int year);

    // Monthly Total Expense
    @Query("""
       SELECT SUM(e.amount)
       FROM Expense e
       WHERE e.user.email = :email
       AND MONTH(e.date) = :month
       AND YEAR(e.date) = :year
       """)
    Double getTotalMonthlyExpense(
            @Param("email") String email,
            @Param("month") int month,
            @Param("year") int year);

    // Monthly Transaction Count
    @Query("""
       SELECT COUNT(e)
       FROM Expense e
       WHERE e.user.email = :email
       AND MONTH(e.date) = :month
       AND YEAR(e.date) = :year
       """)
    Long getMonthlyTransactionCount(
            @Param("email") String email,
            @Param("month") int month,
            @Param("year") int year);


        @Query("""
       SELECT COALESCE(SUM(e.amount), 0)
       FROM Expense e
       WHERE e.user.email = :email
       AND e.date = :date
       """)
        BigDecimal getTotalByDate(String email, LocalDate date);

       @Query("""
       SELECT COALESCE(SUM(e.amount), 0)
       FROM Expense e
       WHERE e.user.email = :email
       AND MONTH(e.date) = :month
       AND YEAR(e.date) = :year
       """)
BigDecimal getTotalByMonth(String email, int month, int year);

       @Query("""
       SELECT new com.mukesh.spfm.dto.CategoryBreakdownDTO(
           e.category.name,
           SUM(e.amount)
       )
       FROM Expense e
       WHERE e.user.email = :email
       GROUP BY e.category.name
       """)
List<CategoryBreakdownDTO> getCategoryBreakdown(String email);

@Query("""
       SELECT new com.mukesh.spfm.dto.DailyTrendDTO(
           e.date,
           SUM(e.amount)
       )
       FROM Expense e
       WHERE e.user.email = :email
       GROUP BY e.date
       ORDER BY e.date ASC
       """)
List<DailyTrendDTO> getDailyTrend(String email);


@Query("""
SELECT e.category, SUM(e.amount)
FROM Expense e
WHERE e.user = :user
GROUP BY e.category
""")
List<Object[]> getCategorySummary(User user);



        @Query("""
           SELECT COALESCE(SUM(e.amount), 0)
           FROM Expense e
           WHERE e.user.id = :userId
           AND e.category.name = :category
           """)
        Double sumByUserIdAndCategory(Long userId, String category);
        

}