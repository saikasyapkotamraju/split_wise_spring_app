package com.example.splitwisespringapp.repository;

import com.example.splitwisespringapp.model.Expense;
import com.example.splitwisespringapp.model.Group;
import com.example.splitwisespringapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    Expense findExpenseById(int id);
}
