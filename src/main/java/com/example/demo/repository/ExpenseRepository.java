package com.example.demo.repository;

import com.example.demo.entity.EntryType;
import com.example.demo.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByCategory(String category);

    List<Expense> findByType(EntryType type);

    List<Expense> findByDateBetween(LocalDate start, LocalDate end);
}
