package com.sk.app.simplecalculator.controller;

import com.sk.app.simplecalculator.services.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/api")
public class CalculatorController {
    
    private final CalculatorService calculatorService;
    
    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }
    
    @GetMapping("/")
    public String home() {
        return "home";
    }
    
    @GetMapping("/calculate")
    public String calculate(@RequestParam("num1") double n1, @RequestParam("num2") double n2, @RequestParam("operator") String operator, Model model) {
        double result = 0;
        switch (operator) {
            case "add" -> result = calculatorService.add(n1, n2);
            case "sub" -> result = calculatorService.sub(n1, n2);
            case "mul" -> result = calculatorService.mul(n1, n2);
            case "div" -> {
                if (n2 != 0) {
                    result = calculatorService.div(n1, n2);
                } else {
                    model.addAttribute("result", "Division by zero is not allowed");
                    model.addAttribute("num1", n1);
                    model.addAttribute("num2", n2);
                    return "result";
                }
            }
            default -> model.addAttribute("error", "Invalid operator");
        }
        model.addAttribute("num1", n1);
        model.addAttribute("num2", n2);
        model.addAttribute("operator", operator);
        model.addAttribute("result", result);
        
        return "result";
    }
}
