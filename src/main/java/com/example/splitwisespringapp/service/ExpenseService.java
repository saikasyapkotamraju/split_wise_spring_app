package com.example.splitwisespringapp.service;

import com.example.splitwisespringapp.SplitInput;
import com.example.splitwisespringapp.SplitStrategy;
import com.example.splitwisespringapp.SplitStrategyFactory;
import com.example.splitwisespringapp.model.*;
import com.example.splitwisespringapp.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseService {
    private final UserService userService;
    private ExpenseRepository expenseRepository;
    private BalanceSheetCacheService balanceSheetCacheService;

    public ExpenseService(ExpenseRepository expenseRepository, BalanceSheetCacheService balanceSheetCacheService, UserService userService)
    {
        this.expenseRepository = expenseRepository;
        this.balanceSheetCacheService = balanceSheetCacheService;
        this.userService = userService;
    }

    public Expense createExpense(String description, double totalValue, User paidBy, Group group)
    {
        Expense newExpense = new Expense();
        newExpense.setDescription(description);
        newExpense.setGroup(group);
        newExpense.setPaidBy(paidBy);
        newExpense.setTotalAmount(totalValue);
        return newExpense;
    }

    public void addExpense(String description, Group group, double totalExpense, User paidBy, String splitStrategy, List<SplitInput> splitInputs)
    {
        Expense newExpense = createExpense(description, totalExpense, paidBy, group);
        SplitStrategy splitStrategyImpl = SplitStrategyFactory.getStrategy(splitStrategy);
        populateUserDetails(splitInputs);
        List<Split> splits = splitStrategyImpl.getSplits(totalExpense, splitInputs);
        for(Split split : splits)
        {
            newExpense.addSplit(split);
        }
        expenseRepository.save(newExpense);

        for(Split split : splits)
        {
            if(split.getUser() == paidBy) continue;
            balanceSheetCacheService.updateBalances(newExpense.getPaidBy().getId(), split.getUser().getId(), split.getValue());
        }
    }

    public void populateUserDetails(List<SplitInput> splitInputs)
    {
        for(SplitInput splitInput : splitInputs)
        {
            splitInput.setUser(userService.findUserById(splitInput.getId()));
        }
    }


}
