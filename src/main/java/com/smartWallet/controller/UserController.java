package com.smartWallet.controller;

import com.smartWallet.dto.RegisterUserRequest;
import com.smartWallet.dto.UserResponse;
import com.smartWallet.repository.UserRepository;
import com.smartWallet.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/smartWallet")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterUserRequest request)
    {
        UserResponse usrResponse = userService.registerUser(request);

        return ResponseEntity.ok(usrResponse);
    }
}
