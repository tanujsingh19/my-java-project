package com.zestyzone.controller;

import com.zestyzone.entity.User;
import com.zestyzone.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserRepository repo;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        repo.save(user);
        return "Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User found = repo.findByEmailAndPassword(
                user.getEmail(),
                user.getPassword()
        );

        if(found != null) {
            return "Login Success";
        } else {
            return "Invalid User";
        }
    }
}