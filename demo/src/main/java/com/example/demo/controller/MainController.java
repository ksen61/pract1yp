package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/calculator")
    public String showCalculator() {
        return "calculator";
    }

    @PostMapping("/calculator")
    public String calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operation,
            Model model) {

        double result = 0;
        String operationSymbol = "";

        switch (operation) {
            case "add":
                result = num1 + num2;
                operationSymbol = "+";
                break;
            case "subtract":
                result = num1 - num2;
                operationSymbol = "-";
                break;
            case "multiply":
                result = num1 * num2;
                operationSymbol = "*";
                break;
            case "divide":
                if (num2 != 0) {
                    result = num1 / num2;
                    operationSymbol = "/";
                } else {
                    model.addAttribute("error", "Деление на ноль невозможно!");
                    model.addAttribute("num1", num1);
                    model.addAttribute("num2", num2);
                    model.addAttribute("operation", operation);
                    return "calculator";
                }
                break;
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", operationSymbol);
        model.addAttribute("result", result);
        return "calculator-result";
    }

    @GetMapping("/currency")
    public String showCurrencyConverter() {
        return "currency";
    }

    @PostMapping("/currency")
    public String convertCurrency(
            @RequestParam double amount,
            @RequestParam String fromCurrency,
            @RequestParam String toCurrency,
            Model model) {

        double usdToEur = 0.92;
        double usdToRub = 90.0;
        double eurToUsd = 1.09;
        double eurToRub = 98.0;
        double rubToUsd = 0.011;
        double rubToEur = 0.0102;

        double result = 0;

        if (fromCurrency.equals("USD") && toCurrency.equals("EUR")) {
            result = amount * usdToEur;
        } else if (fromCurrency.equals("USD") && toCurrency.equals("RUB")) {
            result = amount * usdToRub;
        } else if (fromCurrency.equals("EUR") && toCurrency.equals("USD")) {
            result = amount * eurToUsd;
        } else if (fromCurrency.equals("EUR") && toCurrency.equals("RUB")) {
            result = amount * eurToRub;
        } else if (fromCurrency.equals("RUB") && toCurrency.equals("USD")) {
            result = amount * rubToUsd;
        } else if (fromCurrency.equals("RUB") && toCurrency.equals("EUR")) {
            result = amount * rubToEur;
        } else if (fromCurrency.equals(toCurrency)) {
            result = amount;
        } else {
            model.addAttribute("error", "Конвертация не поддерживается");
            return "currency";
        }

        model.addAttribute("amount", amount);
        model.addAttribute("fromCurrency", fromCurrency);
        model.addAttribute("toCurrency", toCurrency);
        model.addAttribute("result", String.format("%.2f", result));
        return "currency-result";
    }
}