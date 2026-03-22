package com.example.splitwisespringapp.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BalanceSheetCacheService {

    private final RedisTemplate<String, Object> redisTemplate;

    public BalanceSheetCacheService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String getKey(int id) {
        return "user:" + id + ":balance";
    }

    public Map<String, String> getBalanceForUser(int id) {

        Map<Object, Object> entries = redisTemplate.opsForHash().entries(getKey(id));

        Map<String, String> result = new HashMap<>();

        for (Map.Entry<Object, Object> entry : entries.entrySet()) {
            String otherUserId = entry.getKey().toString();
            String balance = entry.getValue().toString();
            result.put(otherUserId, balance);
        }

        return result;
    }

    public void updateBalances(int user1, int user2, double amount) {
        System.out.println("User 1: " +user1 + " user 2 : " + user2 + " amount : " + amount);
        double roundedAmount = Math.round(amount * 100.0) / 100.0;

        redisTemplate.opsForHash().increment(
                getKey(user1),
                String.valueOf(user2),
                roundedAmount
        );

        redisTemplate.opsForHash().increment(
                getKey(user2),
                String.valueOf(user1),
                -roundedAmount
        );
    }
}