package com.bank.bank_app.service;

import com.bank.bank_app.port.BankRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository  // Muy importante
public class BankRepositoryImpl implements BankRepository {

    private final Map<String, Double> accounts = new HashMap<>();

    public BankRepositoryImpl() {
        accounts.put("123", 1250.75);
        accounts.put("456", 980.50);
        accounts.put("789", 5000.00);
    }

    @Override
    public double getBalance(String accountId) {
        return accounts.getOrDefault(accountId, 0.0);
    }

    @Override
    public void updateBalance(String accountId, double newBalance) {
        accounts.put(accountId, newBalance);
    }
}
