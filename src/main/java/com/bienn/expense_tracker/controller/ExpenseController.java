package com.bienn.expense_tracker.controller;

import com.bienn.expense_tracker.entity.Expense;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.bienn.expense_tracker.service.ExpenseService;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/expenses")
    public Expense saveExpense(@Valid @RequestBody Expense expense) {
        return expenseService.saveExpense(expense);
    }

    @GetMapping("/expenses")
    public List<Expense> getAllExpenses() {
        return expenseService.findAllExpenses();
    }

    @GetMapping("/expenses/{id}")
    public Expense getExpenseById(@PathVariable Long id) {
        return expenseService.findExpenseById(id);
    }

    @DeleteMapping("/expenses/{id}")
    public void deleteExpenseById(@PathVariable Long id) {
        expenseService.deleteExpenseById(id);
    }

    @PutMapping("/expenses/{id}")
    public Expense updateExpense(@PathVariable Long id, @Valid @RequestBody Expense updateExpense ) {
        return expenseService.updateExpense(id, updateExpense);
    }

}
