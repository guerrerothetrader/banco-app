package com.bank.bank_app.port;

public interface BankService {
    double getBalance(String accountId);
    void deposit(String accountId, double amount);
    boolean withdraw(String accountId, double amount);
}
