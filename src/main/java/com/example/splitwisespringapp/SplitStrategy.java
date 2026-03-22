package com.example.splitwisespringapp;

import com.example.splitwisespringapp.SplitInput;
import com.example.splitwisespringapp.model.Split;
import com.example.splitwisespringapp.model.User;
import com.example.splitwisespringapp.service.UserService;

import java.util.ArrayList;
import java.util.List;

public abstract class SplitStrategy {
    public abstract List<Split> getSplits(double totalValue, List<SplitInput> splitInputs);
}

class FixedSplitStrategy extends SplitStrategy
{
    public List<Split> getSplits(double totalValue, List<SplitInput> splitInputs)
    {
        List<Split> splits = new ArrayList<>();
        for(SplitInput splitInput : splitInputs)
        {
            Split split = new Split();
            split.setUser(splitInput.getUser());
            split.setValue(splitInput.getValue());
            splits.add(split);
        }
        return splits;
    }
}

class EqualSplitStrategy extends SplitStrategy
{
    public List<Split> getSplits(double totalValue, List<SplitInput> splitInputs)
    {
        List<Split> splits = new ArrayList<>();
        for(SplitInput splitInput : splitInputs)
        {
            Split split = new Split();
            split.setUser(splitInput.getUser());
            split.setValue(totalValue / splitInputs.size());
            splits.add(split);
        }
        return splits;
    }
}

class PercentageSplitStrategy extends SplitStrategy
{
    public List<Split> getSplits(double totalValue, List<SplitInput> splitInputs)
    {
        List<Split> splits = new ArrayList<>();
        for(SplitInput splitInput : splitInputs)
        {
            Split split = new Split();
            split.setUser(splitInput.getUser());
            split.setValue(totalValue * splitInput.getValue() / 100);
            splits.add(split);
        }
        return splits;
    }
}
