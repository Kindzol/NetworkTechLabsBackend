package org.example.pharmacyproject.controller;

import org.example.pharmacyproject.controller.dto.CreateUserResponseDto;
import org.example.pharmacyproject.controller.dto.UserResponseDto;
import org.example.pharmacyproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public UserResponseDto getUser(@PathVariable Long id) {
       return userService.getUser(id);
    }

    @PostMapping
    public CreateUserResponseDto createUser(@RequestBody CreateUserResponseDto user){
       return userService.createUser(user);
    }

//    @PostMapping("/login")
//    public String loginUser(){
//        // TODO: Implement the logic to login a user
//        // create login dto
//        //create user service with user verification with hashed token
//        //return user login cto with token
//        return "token";
//    }

    @GetMapping("/me")
    public UserResponseDto getMe(Principal principal) {
        return userService.getUserByUsername(principal.getName());
    }
}