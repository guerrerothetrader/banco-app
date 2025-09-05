package com.bank.bank_app.controller;

import com.bank.bank_app.port.BankService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

@RestController
public class BalanceController {

    private final BankService bankService;

    public BalanceController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping(value = "/balance", produces = MediaType.TEXT_HTML_VALUE)
    public String balance(@RequestParam String account) {
        double saldo = bankService.getBalance(account);
        return buildPage("Saldo de la cuenta " + account + ": $" + saldo);
    }

    @PostMapping(value = "/deposit", produces = MediaType.TEXT_HTML_VALUE)
    public String deposit(@RequestParam String account, @RequestParam double amount) {
        bankService.deposit(account, amount);
        return buildPage("Depósito de $" + amount + " en la cuenta " + account + " realizado con éxito.");
    }

    @PostMapping(value = "/withdraw", produces = MediaType.TEXT_HTML_VALUE)
    public String withdraw(@RequestParam String account, @RequestParam double amount) {
        bankService.withdraw(account, amount);
        return buildPage("Retiro de $" + amount + " en la cuenta " + account + " realizado con éxito.");
    }

    private String buildPage(String message) {
    return "<!DOCTYPE html>" +
            "<html lang='es'>" +
            "<head>" +
            "<meta charset='UTF-8'>" +
            "<title>Bank App</title>" +
            "<style>" +
            "body { font-family: Arial, sans-serif; background: #f5f7fa; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }" +
            ".card { background: #fff; padding: 30px 40px; border-radius: 12px; box-shadow: 0px 4px 12px rgba(0,0,0,0.1); text-align: center; width: 400px; }" +
            "h1 { color: #134B70; margin-bottom: 20px; }" +
            "p { font-size: 16px; color: #201E43; margin-bottom: 20px; }" +
            "a { display: inline-block; padding: 10px 20px; background: #134B70; color: #fff; text-decoration: none; border-radius: 6px; transition: background 0.3s; }" +
            "a:hover { background: #201E43; }" +
            "</style>" +
            "</head>" +
            "<body>" +
            "<div class='card'>" +
            "<h1>💳 Banco App</h1>" +
            "<p>" + message + "</p>" +
            "<a href='/index.html'>Volver al inicio</a>" +
            "</div>" +
            "</body>" +
            "</html>";
}
}