package com.example.splitwisespringapp;

import com.example.splitwisespringapp.model.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SplitInput {
    int id;
    double value;
    User user;
}
