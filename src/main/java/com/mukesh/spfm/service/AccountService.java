package com.mukesh.spfm.service;

import com.mukesh.spfm.entity.Account;
import com.mukesh.spfm.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public List<Account> getUserAccounts(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }
}