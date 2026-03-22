package com.example.splitwisespringapp.service;

import com.example.splitwisespringapp.model.Expense;
import com.example.splitwisespringapp.model.Split;
import com.example.splitwisespringapp.model.User;
import com.example.splitwisespringapp.repository.SplitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SplitService {
    private SplitRepository splitRepository;

    public SplitService(SplitRepository splitRepository)
    {
        this.splitRepository = splitRepository;
    }

    public Split findSplitById(int id)
    {
        return splitRepository.findSplitById(id);
    }

    public Split findSplitByExpenseId(int id)
    {
        return splitRepository.findSplitByExpense_Id(id);
    }

    public void createSplit(double value, User user)
    {
        Split newSplit = new Split();
        newSplit.setValue(value);
        newSplit.setUser(user);
        splitRepository.save(newSplit);
    }

}
