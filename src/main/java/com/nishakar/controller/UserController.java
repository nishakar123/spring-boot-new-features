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

    @PostMapping("/user/create")
    public UserRecords createUser(@RequestBody final UserRecords userRecords) {
        log.info("UserController -> createUser !");
        final Users user = userMapper.userRecordToUser(userRecords);
        final Users savedUser = userService.createUser(user);
        return userMapper.userToUserRecord(savedUser);
    }

    @GetMapping("/user/id/{id}")
    public UserRecords userById(@PathVariable int id) {
        log.info("UserController -> userById !");
        final Users user = userService.findByUserId(id);
        return userMapper.userToUserRecord(user);
    }

    @GetMapping("/user/name/{username}")
    public UserRecords userByName(@PathVariable String username) {
        log.info("UserController -> userByName !");
        final Users byUsername = userService.findByUsername(username);
        return userMapper.userToUserRecord(byUsername);
    }

    @GetMapping("/email/{email}")
    public List<UserRecords> userByEmail(@PathVariable String email) {
        log.info("UserController -> userByEmail !");
        final List<Users> userList = userService.findByEmail(email);
        return userMapper.usersToUserRecords(userList);
    }

    @GetMapping("/user/all")
    public List<UserRecords> userAll() {
        log.info("UserController -> userAll !");
        final List<Users> userList = userService.findAll();
        return userMapper.usersToUserRecords(userList);
    }

    @PutMapping("/user/update/{id}")
    public UserRecords updateUser(@PathVariable Integer id, @RequestBody final UserRecords userRecords) {
        log.info("UserController -> updateUser !");
        final Users user = userMapper.userRecordToUser(userRecords);
        return userMapper.userToUserRecord(userService.updateUser(id, user));
    }

    @DeleteMapping("/user/delete/{id}")
    public void deleteUser(@PathVariable Integer id) {
        log.info("UserController -> deleteUser !");
        userService.deleteUser(id);
    }
}
