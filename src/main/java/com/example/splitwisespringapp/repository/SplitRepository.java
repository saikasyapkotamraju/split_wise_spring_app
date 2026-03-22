package com.example.splitwisespringapp.repository;

import com.example.splitwisespringapp.model.Split;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SplitRepository extends JpaRepository<Split, Integer> {
    Split findSplitById(int id);
    Split findSplitByExpense_Id(int expense_id);
}
