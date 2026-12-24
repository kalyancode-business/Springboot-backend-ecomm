package com.spring_ecomm_backend.service.userService;

import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.User;

import java.util.Optional;

public interface UserService {
    public User findUserById(Long userId)throws UserException;
    public Optional<User> findUserProfileByJwt(String jwt)throws UserException;
}