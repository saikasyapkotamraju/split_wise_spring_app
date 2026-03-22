package com.example.splitwisespringapp.service;

import com.example.splitwisespringapp.model.Group;
import com.example.splitwisespringapp.model.User;
import com.example.splitwisespringapp.repository.GroupRepository;
import jakarta.persistence.GeneratedValue;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {
    private GroupRepository groupRepository;

    public GroupService(GroupRepository groupRepository)
    {
        this.groupRepository = groupRepository;
    }

    public Group findGroupById(int id)
    {
        return groupRepository.findGroupById(id);
    }

    public void createGroup(String name, String description)
    {
        Group newGroup = new Group();
        newGroup.setName(name);
        newGroup.setDescription(description);
        groupRepository.save(newGroup);
    }

    public void addUserToGroup(User user, Group group)
    {
        group.addUser(user);
        groupRepository.save(group);
    }

    public void addUsersToGroup(List<User> users, Group group)
    {
        for(User user : users)
        {
            group.addUser(user);
        }

        groupRepository.save(group);
    }
}
