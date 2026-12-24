package com.spring_ecomm_backend.config;

import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailSecurityService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<User> userData = userRepository.findByEmail(username);
        if(userData.isPresent()){
            User user = userData.get();
            System.out.println(user);
            return new UserDetailImpl(user);
        }else{
            throw  new UsernameNotFoundException("User not found..........!");
        }
    }
}
