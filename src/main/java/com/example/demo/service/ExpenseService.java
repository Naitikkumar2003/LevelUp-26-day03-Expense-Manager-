package com.example.demo.service;

import com.example.demo.entity.EntryType;
import com.example.demo.entity.Expense;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repo;

    public Expense createExpense(Expense expense) {
        return repo.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return repo.findAll();
    }

    public Expense getEntrybyId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with id " + id));
    }

    public Expense updateExpense(Long id, Expense newExpense) {
        Expense expense = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id " + id));

        expense.setType(newExpense.getType());
        expense.setAmount(newExpense.getAmount());
        expense.setCategory(newExpense.getCategory());
        expense.setDate(newExpense.getDate());
        expense.setDescription(newExpense.getDescription());

        return repo.save(expense);
    }

    public void deleteExpense(Long id) {
        Expense expense = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id " + id));
        repo.delete(expense);
    }

    public Map<String, Double> getSummary() {
        List<Expense> all = repo.findAll();

        double income = all.stream()
                .filter(e -> EntryType.INCOME.equals(e.getType()))
                .mapToDouble(Expense::getAmount)
                .sum();

        double expense = all.stream()
                .filter(e -> EntryType.EXPENSE.equals(e.getType()))
                .mapToDouble(Expense::getAmount)
                .sum();

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", income);
        summary.put("totalExpense", expense);
        summary.put("balance", income - expense);

        return summary;
    }

    public List<Expense> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Expense> getByType(EntryType type) {
        return repo.findByType(type);
    }

    public List<Expense> getByDateRange(LocalDate start, LocalDate end) {
        return repo.findByDateBetween(start, end);
    }
}
