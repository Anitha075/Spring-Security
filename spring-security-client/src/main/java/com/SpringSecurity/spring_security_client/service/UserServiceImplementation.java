package com.SpringSecurity.spring_security_client.service;

import com.SpringSecurity.spring_security_client.Model.UserModel;
import com.SpringSecurity.spring_security_client.Repository.UserRepository;
import com.SpringSecurity.spring_security_client.Repository.VerificationTokenREpo;
import com.SpringSecurity.spring_security_client.entity.User;
import com.SpringSecurity.spring_security_client.entity.VerificationToken;
import org.hibernate.annotations.Array;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private VerificationTokenREpo verificationTokenREpo;

    @Override
    public User registerUser(UserModel userModel) {
       User user=new User();
       user.setEmail(userModel.getEmail());
       user.setFirstName(userModel.getFirstName());
       user.setLastName(userModel.getLastName());
       user.setRole("USER");
       user.setPassword(passwordEncoder.encode(userModel.getPassword()));
       userRepository.save(user);
       return user;
    }

    @Override
    public void saveVerificationTokenForUser(String token, User user) {
        VerificationToken verificationToken=new VerificationToken(user,token);
         verificationTokenREpo.save(verificationToken);

    }
}
