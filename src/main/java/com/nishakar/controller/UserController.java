package com.nishakar.controller;

import com.nishakar.records.UserRecords;
import com.nishakar.entity.Users;
import com.nishakar.mapper.UserMapper;
import com.nishakar.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private final UserMapper userMapper;

    @PostMapping("/create")
    public UserRecords createUser(@RequestBody final UserRecords userRecords) {
        log.info("UserController -> createUser !");
        final Users users = userMapper.mapFromUserDTOtoUsers(userRecords);
        final Users user = userService.createUser(users);
        return userMapper.userToUserDTO(user);
    }

    @GetMapping("/user/id/{id}")
    public UserRecords userById(@PathVariable int id) {
        log.info("UserController -> userById !");
        final Users user = userService.findByUserId(id);
        return userMapper.userToUserDTO(user);
    }

    @GetMapping("/user/name/{username}")
    public UserRecords userByName(@PathVariable String username) {
        log.info("UserController -> userByName !");
        final Users byUsername = userService.findByUsername(username);
        return userMapper.userToUserDTO(byUsername);
    }

    @GetMapping("/email/{email}")
    public List<UserRecords> userByEmail(@PathVariable String email) {
        log.info("UserController -> userByEmail !");
        final List<Users> userList = userService.findByEmail(email);
        return userMapper.usersToUserDTOs(userList);
    }
}
