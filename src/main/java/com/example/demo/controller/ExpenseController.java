package com.example.demo.controller;

import com.example.demo.entity.EntryType;
import com.example.demo.entity.Expense;
import com.example.demo.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/entries")
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    //  Create Expense
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Expense addExpense(@Valid @RequestBody Expense expense) {
        return service.createExpense(expense);
    }

    //  Get All Expenses
    @GetMapping
    public List<Expense> getExpenses() {
        return service.getAllExpenses();
    }

    //  Get Expense By ID
    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Long id) {
        return service.getEntrybyId(id);
    }

    //  Update Expense
    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id,@Valid @RequestBody Expense expense) {
        return service.updateExpense(id, expense);
    }

    //  Delete Expense
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(@PathVariable Long id) {
        service.deleteExpense(id);
    }

    //  Summary Endpoint
    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        return service.getSummary();
    }
    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/type/{type}")
    public List<Expense> getByType(@PathVariable EntryType type) {
        return service.getByType(type);
    }

    @GetMapping("/date-range")
    public List<Expense> getByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return service.getByDateRange(start, end);
    }

}
