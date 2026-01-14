package com.taskmanagement.controllers;

import com.taskmanagement.dto.UserDto;
import com.taskmanagement.services.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@CrossOrigin("*")
//@AllArgsConstructor
public class AuthController {
    private final AuthService authService;

    public  AuthController(AuthService authService){
        this.authService = authService;
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDto user) {
        UserDto dbUser = authService.login(user);
        if (dbUser == null) {
            return new ResponseEntity<>("Wrong email or password", HttpStatus.UNAUTHORIZED);
        }
        return new ResponseEntity<>(dbUser, HttpStatus.OK);
    }
}
