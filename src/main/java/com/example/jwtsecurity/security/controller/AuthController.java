package com.example.jwtsecurity.security.controller;

import com.example.jwtsecurity.security.dto.LoginRequest;
import com.example.jwtsecurity.security.dto.LoginResponse;
import com.example.jwtsecurity.security.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtService jwtService;

    @PostMapping("/login")

    public LoginResponse login(

            @RequestBody LoginRequest request){

        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getUsername(),

                        request.getPassword()

                )

        );

        String token=

                jwtService.generateToken(

                        request.getUsername());

        return new LoginResponse(token);

    }

}