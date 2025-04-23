package org.example.pharmacyproject.service;

import org.example.pharmacyproject.controller.dto.CreateUserResponseDto;
import org.example.pharmacyproject.controller.dto.UserResponseDto;
import org.example.pharmacyproject.infrastucture.entity.UserEntity;
import org.example.pharmacyproject.infrastucture.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final IUserRepository userRepository;

    @Autowired
    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public CreateUserResponseDto createUser(CreateUserResponseDto userDto){
        var userEntity = new UserEntity();

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        var hashedPassword = passwordEncoder.encode(userDto.getPassword());

        userEntity.setUsername(userDto.getUsername());
        userEntity.setPassword(hashedPassword);

        var savedUser = userRepository.save(userEntity);
        return new CreateUserResponseDto(savedUser.getUsername(), savedUser.getPassword(), savedUser.getId());
    }

    public UserResponseDto getUserById(Long id) {
        var user=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        return new UserResponseDto(user.getId(), user.getUsername());
    }
}
