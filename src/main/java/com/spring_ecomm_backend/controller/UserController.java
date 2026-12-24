package com.spring_ecomm_backend.controller;


import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<Optional<User>> getUserProfile(
            @RequestHeader("Authorization") String jwt) throws UserException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);
        return ResponseEntity.ok(user);
    }
}
