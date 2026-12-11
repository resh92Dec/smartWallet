package com.smartWallet.service;

import com.smartWallet.dto.RegisterUserRequest;
import com.smartWallet.dto.UserResponse;
import com.smartWallet.entity.User;
import com.smartWallet.exception.EmailAlreadyExistsException;
import com.smartWallet.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse registerUser(RegisterUserRequest request)
    {
        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw  new EmailAlreadyExistsException("Email already registered");
        }
        user.setEmail(request.getEmail());

        // Password hashing using BCrypt, set in config folder (SecurityConfig)
        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );
        user.setCreatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();

        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setEmail(savedUser.getEmail());

        return response;
    }
}
