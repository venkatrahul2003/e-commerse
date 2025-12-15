package com.rahul.ecommerce.service;

import com.rahul.ecommerce.dto.LoginRequest;
import com.rahul.ecommerce.dto.SignUpRequest;
import com.rahul.ecommerce.model.User;
import com.rahul.ecommerce.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    JwtService jwtService;

    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    UserRepository userRepository;
    public AuthService(UserRepository userRepository,JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public User signup(SignUpRequest req) {
        User u = new User();
        u.setFirstName(req.firstName);
        u.setLastName(req.lastName);
        u.setEmail(req.email);
        u.setUsername(req.username);
        u.setPassword(bCryptPasswordEncoder.encode(req.password));
        u.setPhone(req.phone);
        return userRepository.save(u);
    }
    public String login(LoginRequest req) {
        User u = userRepository.findByEmail(req.email);
        System.out.println("User from DB: " + u);

        if (u == null) return "USER_NOT_FOUND";

        boolean passwordMatch = bCryptPasswordEncoder.matches(req.password, u.getPassword());
        System.out.println("Password matches: " + passwordMatch);

        if (!passwordMatch) return "WRONG_PASSWORD";

        String token = jwtService.generateToken(u.getEmail());
        System.out.println("Generated token: " + token);

        return token;
    }



}
