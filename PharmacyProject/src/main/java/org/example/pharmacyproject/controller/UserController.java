package org.example.pharmacyproject.controller;

import jakarta.validation.Valid;
import org.example.pharmacyproject.controller.dto.CreateUserResponseDto;
import org.example.pharmacyproject.controller.dto.UserDTO;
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
    public CreateUserResponseDto createUser(@Valid @RequestBody UserDTO userDto){
        return userService.createUser(userDto);
    }

    @GetMapping("/me")
    public UserResponseDto getMe(Principal principal) {
        return userService.getUserByUsername(principal.getName());
    }
}