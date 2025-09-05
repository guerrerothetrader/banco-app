package com.bank.bank_app.service;

import com.bank.bank_app.port.BankRepository;
import com.bank.bank_app.port.BankService;
import org.springframework.stereotype.Service;

@Service
public class BankServiceImpl implements BankService {

    private final BankRepository bankRepository;

    public BankServiceImpl(BankRepository bankRepository) {
        this.bankRepository = bankRepository;
    }

    @Override
    public double getBalance(String accountId) {
        return bankRepository.getBalance(accountId);
    }

    @Override
    public void deposit(String accountId, double amount) {
        bankRepository.updateBalance(accountId, bankRepository.getBalance(accountId) + amount);
    }

    @Override
    public boolean withdraw(String accountId, double amount) {
        double currentBalance = bankRepository.getBalance(accountId);
        if (currentBalance >= amount) {
            bankRepository.updateBalance(accountId, currentBalance - amount);
            return true;
        }
        return false;
    }
}
