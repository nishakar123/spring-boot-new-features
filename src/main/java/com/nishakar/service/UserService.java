package com.nishakar.service;

import com.nishakar.entity.Users;
import com.nishakar.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    public Users createUser(Users user) {
        log.info("UserService -> createUser !");
        return userRepository.save(user);
    }

    public Users findByUserId(Integer userId) {
        log.info("UserService -> findByUserId !");
        final Optional<Users> byId = userRepository.findById(userId);
        return byId.orElseThrow(() -> new RuntimeException("User not found with id : " + userId));
    }

    public Users findByUsername(String username) {
        log.info("UserService -> findByUsername !");
        final Optional<Users> byUsername = userRepository.findByUsername(username);
        return byUsername.orElseThrow(() -> new RuntimeException("User not found with username: " + username));
    }

    public List<Users> findByEmail(String email) {
        log.info("UserService -> findByEmail !");
        final Optional<List<Users>> user = userRepository.findByEmail(email);
        return user.orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    public List<Users> findAll() {
        log.info("UserService -> findAll !");
        return userRepository.findAll();
    }

    public Users updateUser(Integer id,Users user) {
        log.info("UserService -> updateUser !");
        final Users usr = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id : " + user.getId()));
        usr.setUsername(user.getUsername());
        usr.setPassword(user.getPassword());
        usr.setUserType(user.getUserType());
        usr.setName(user.getName());
        usr.setAge(user.getAge());
        usr.setGender(user.getGender());
        usr.setPhone(user.getPhone());
        usr.setEmail(user.getEmail());
        usr.setAddress(user.getAddress());
        usr.setIsActive(user.getIsActive());
        return userRepository.save(usr);
    }

    public void deleteUser(Integer id) {
        log.info("UserService -> deleteUser !");
        userRepository.deleteById(id);
    }

}
