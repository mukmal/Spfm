package com.mukesh.spfm.service;

import com.mukesh.spfm.entity.Income;
import com.mukesh.spfm.repository.IncomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncomeService {

    private final IncomeRepository incomeRepository;

    public IncomeService(IncomeRepository incomeRepository) {
        this.incomeRepository = incomeRepository;
    }

    public Income addIncome(Income income) {
        return incomeRepository.save(income);
    }

    public List<Income> getUserIncome(Long userId) {
        return incomeRepository.findByUserId(userId);
    }

    public void deleteIncome(Long id) {
        incomeRepository.deleteById(id);
    }
}