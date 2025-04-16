package org.example.pharmacyproject.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping(value="/{id}")
    public String getUser(@PathVariable Long id) {
        // TODO: Implement the logic to retrieve user details by ID
        // create user dto
        //create user service
        //create user entity- username (unique), password, email (unique), id
        //create user repository
        //return user from db with id
        return "User";
    }

    @PostMapping
    public String createUser(){
        // TODO: Implement the logic to create a new user
        // create user dto
        //create user service, validate data, hash password and save hashed password
        return "user created";
    }

    @PostMapping("/login")
    public String loginUser(){
        // TODO: Implement the logic to login a user
        // create login dto
        //create user service with user verification with hashed token
        //return user login cto with token
        return "token";
    }

}
