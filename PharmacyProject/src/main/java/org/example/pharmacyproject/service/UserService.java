package org.example.pharmacyproject.service;

import org.example.pharmacyproject.controller.dto.CreateUserResponseDto;
import org.example.pharmacyproject.controller.dto.UserDTO;
import org.example.pharmacyproject.controller.dto.UserResponseDto;
import org.example.pharmacyproject.infrastucture.entity.UserEntity;
import org.example.pharmacyproject.infrastucture.repository.IUserRepository;
import org.example.pharmacyproject.service.errors.UserAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final IUserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(IUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public CreateUserResponseDto createUser(UserDTO userDto){
        if (userRepository.existsByUsername(userDto.getUsername())) {
            throw new UserAlreadyExistsException("User with username: " + userDto.getUsername() + " already exists.");
        }

        var userEntity = new UserEntity();
        var hashedPassword = passwordEncoder.encode(userDto.getPassword());
        userEntity.setUsername(userDto.getUsername());
        userEntity.setPassword(hashedPassword);

        var savedUser = userRepository.save(userEntity);
        return new CreateUserResponseDto(savedUser.getUsername(), savedUser.getPassword(), savedUser.getId());
    }

    public UserResponseDto getUser(Long id) {
        var user=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        return new UserResponseDto(user.getId(), user.getUsername());
    }

    public UserResponseDto getUserByUsername(String username) {
        var user=userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
        return new UserResponseDto(user.getId(), user.getUsername());
    }
}
