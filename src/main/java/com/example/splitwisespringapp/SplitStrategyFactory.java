package com.example.splitwisespringapp;

public class SplitStrategyFactory {
    public static SplitStrategy getStrategy(String splitStrategy)
    {
        if(splitStrategy.equalsIgnoreCase("FIXED"))
        {
            return new FixedSplitStrategy();
        }
        else if(splitStrategy.equalsIgnoreCase("EQUAL"))
        {
            return new EqualSplitStrategy();
        }
        else if(splitStrategy.equalsIgnoreCase("PERCENTAGE"))
        {
            return new PercentageSplitStrategy();
        }
        return null;
    }
}
