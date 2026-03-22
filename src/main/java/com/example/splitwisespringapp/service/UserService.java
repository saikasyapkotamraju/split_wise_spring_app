package com.example.splitwisespringapp.service;

import com.example.splitwisespringapp.model.User;
import com.example.splitwisespringapp.repository.UserRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public void createUser(String name, String email)
    {
        User newUser = new User(name, email);
        userRepository.save(newUser);
    }

    public User findUserById(int id)
    {
        return userRepository.findUserById(id);
    }

    public User findUserByNameAndEmail(String name, String email)
    {
        return userRepository.findUserByNameAndEmail(name, email);
    }
}
