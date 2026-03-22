package com.example.splitwisespringapp.controller;

import com.example.splitwisespringapp.model.Group;
import com.example.splitwisespringapp.model.User;
import com.example.splitwisespringapp.service.GroupService;
import com.example.splitwisespringapp.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/groups")
public class GroupController {
    private GroupService groupService;
    private UserService userService;

    public GroupController(GroupService groupService, UserService userService)
    {
        this.groupService = groupService;
        this.userService = userService;
    }

    @PostMapping("/create")
    public void createGroup(@RequestParam String name, @RequestParam String description)
    {
        groupService.createGroup(name, description);
    }

    @PostMapping("/adduser")
    public void addUserToGroup(@RequestParam String name, @RequestParam String email, @RequestParam int groupId)
    {
        User user = userService.findUserByNameAndEmail(name, email);
        Group group = groupService.findGroupById(groupId);
        groupService.addUserToGroup(user, group);
    }
}
