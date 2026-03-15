package com.Neetesh.Product.Controller;

import com.Neetesh.Product.Model.User;
import com.Neetesh.Product.Service.UserService;
import com.Neetesh.Product.Dto.LoginRequest;
import com.Neetesh.Product.Security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService service;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request){

        User user = service.login(request.getEmail(), request.getPassword());

        if(user != null){
            return jwtUtil.generateToken(user.getEmail());
        }

        return "Invalid Credentials";
    }
}