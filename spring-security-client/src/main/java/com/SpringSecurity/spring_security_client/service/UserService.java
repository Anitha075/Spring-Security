package com.SpringSecurity.spring_security_client.service;

import com.SpringSecurity.spring_security_client.Model.UserModel;
import com.SpringSecurity.spring_security_client.entity.User;

public interface UserService {
    User registerUser(UserModel userModel);

    void saveVerificationTokenForUser(String token, User user);
}
