package org.example.socialmediabe.controller;

import lombok.RequiredArgsConstructor;
import org.example.socialmediabe.model.User;
import org.example.socialmediabe.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    @GetMapping("/{email}")
    public String getUserByEmail(@PathVariable String email){
        return userService.getUserByEmail(email);
    };

    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    };

}



