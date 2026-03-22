package com.example.splitwisespringapp.repository;

import com.example.splitwisespringapp.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {
    Group findGroupById(int id);
}
