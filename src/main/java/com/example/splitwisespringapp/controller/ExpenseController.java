package com.example.splitwisespringapp.controller;

import com.example.splitwisespringapp.SplitInput;
import com.example.splitwisespringapp.model.Group;
import com.example.splitwisespringapp.model.User;
import com.example.splitwisespringapp.service.ExpenseService;
import com.example.splitwisespringapp.service.GroupService;
import com.example.splitwisespringapp.service.UserService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private ExpenseService expenseService;
    private GroupService groupService;
    private UserService userService;

    public ExpenseController(ExpenseService expenseService, GroupService groupService, UserService userService)
    {
        this.expenseService = expenseService;
        this.groupService = groupService;
        this.userService = userService;
    }

    @PostMapping("/addexpense")
    public void addExpense(@RequestParam String description, @RequestParam int groupId, @RequestParam double total,
                           @RequestParam int paidUserId, @RequestParam String strategy, @RequestBody List<SplitInput> splitInputList)
    {
        Group group = groupService.findGroupById(groupId);
        User paidUser = userService.findUserById(paidUserId);
        expenseService.addExpense(description, group, total, paidUser, strategy, splitInputList);
    }
}

