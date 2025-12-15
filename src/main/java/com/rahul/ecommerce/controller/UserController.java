package com.rahul.ecommerce.controller;

import com.rahul.ecommerce.dto.LoginRequest;
import com.rahul.ecommerce.dto.SignUpRequest;
import com.rahul.ecommerce.model.User;
import com.rahul.ecommerce.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {


    private final AuthService authService;
    public UserController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/signup")
    public User  singup(@RequestBody SignUpRequest sign) {

        return authService.signup(sign);
    }

    @PostMapping("/login")
    public String  login(@RequestBody LoginRequest login) {
        return authService.login(login);
    }

    @GetMapping("/hello")
    public String hello() {
        return "secured";
    }

}
