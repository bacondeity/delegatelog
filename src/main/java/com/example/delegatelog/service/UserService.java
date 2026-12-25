package com.example.delegatelog.service;

import com.example.delegatelog.db.UserRepository;
import com.example.delegatelog.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class UserService {
    private final UserRepository userRepository;
    List<User> users = new ArrayList<>();
    private final PasswordEncoder passwordEncoder;

    public void addUser(User u) {userRepository.save(u);}

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(User user, User pw){
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("This email has already been registered");
        }
        user.setPw(passwordEncoder.encode(user.getPw()));
        userRepository.save(user);
    }
}
