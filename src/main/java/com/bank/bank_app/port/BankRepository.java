package com.bank.bank_app.port;

public interface BankRepository {
    double getBalance(String accountId);
    void updateBalance(String accountId, double newBalance);
}
