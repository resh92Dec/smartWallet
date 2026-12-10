package com.smartWallet.service;

import com.smartWallet.dto.RegisterUserRequest;
import com.smartWallet.dto.UserResponse;
import com.smartWallet.entitty.User;
import com.smartWallet.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface UserService {

     UserResponse registerUser(RegisterUserRequest request);

}
