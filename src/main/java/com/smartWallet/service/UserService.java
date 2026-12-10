package com.smartWallet.service;

import com.smartWallet.dto.RegisterUserRequest;
import com.smartWallet.dto.UserResponse;

public interface UserService {

     UserResponse registerUser(RegisterUserRequest request);

}
