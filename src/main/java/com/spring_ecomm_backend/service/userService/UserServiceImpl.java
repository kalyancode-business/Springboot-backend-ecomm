package com.spring_ecomm_backend.service.userService;

import com.spring_ecomm_backend.config.JwtProvider;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private JwtProvider jwtProvider;

    public UserServiceImpl(UserRepository userRepository, JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.jwtProvider = jwtProvider;
    }

    @Override
    public User findUserById(Long userId) throws UserException {
        Optional<User>  user = userRepository.findById(userId);
        if(user.isPresent()){
            return  user.get();
        }
        throw  new UserException("User not found with this id");
    }

    @Override
    public Optional<User> findUserProfileByJwt(String jwt) throws UserException {

        String token = jwt.split("Bearer ")[1];

        String email = jwtProvider.getEmailFromToken(token);

        Optional<User> user = userRepository.findByEmail(email);

        if(user == null){
            throw  new UserException("user not found with this jwt email");
        }
        return user;
    }
}
