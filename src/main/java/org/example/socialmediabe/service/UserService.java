package org.example.socialmediabe.service;

import org.example.socialmediabe.model.User;

import lombok.RequiredArgsConstructor;
import org.example.socialmediabe.repository.UserRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@Service
@RequiredArgsConstructor // creates a constructor with final methods as param only
public class UserService {
    private final UserRepo userRepo;

    public String getUserByEmail(String email){
        return userRepo.findByEmail(email);
    };

    public User createUser(User user){
        return userRepo.save(user);
    };

}


