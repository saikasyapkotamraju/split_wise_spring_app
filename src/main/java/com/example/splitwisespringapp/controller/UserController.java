package com.example.splitwisespringapp.controller;

import com.example.splitwisespringapp.repository.UserRepository;
import com.example.splitwisespringapp.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;
    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/create")
    public void createUser(@RequestParam String name, @RequestParam String email)
    {
        userService.createUser(name, email);
    }

}
