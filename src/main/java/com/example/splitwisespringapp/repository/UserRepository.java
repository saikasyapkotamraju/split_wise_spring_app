package com.example.splitwisespringapp.repository;

import com.example.splitwisespringapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User findUserById(int id);
    User findUserByEmail(String email);
    User findUserByNameAndEmail(String name, String email);
}
