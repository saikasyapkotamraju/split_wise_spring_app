package com.example.splitwisespringapp.controller;

import com.example.splitwisespringapp.service.BalanceSheetCacheService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/balances")
public class BalanceSheetController {
    private BalanceSheetCacheService balanceSheetCacheService;

    public BalanceSheetController(BalanceSheetCacheService balanceSheetCacheService)
    {
        this.balanceSheetCacheService = balanceSheetCacheService;
    }

    @PostMapping("/userid")
    public Map<String, String> getUserBalance(@RequestParam  int userId)
    {
        return balanceSheetCacheService.getBalanceForUser(userId);
    }
}
