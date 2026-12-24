package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.config.JwtProvider;
import com.spring_ecomm_backend.dto.JwtAuthResponse;
import com.spring_ecomm_backend.dto.LoginRequest;
import com.spring_ecomm_backend.dto.RegisterRequest;
import com.spring_ecomm_backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtProvider jwtProvider;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody LoginRequest request){

        UserDetails userDetails = authentic(request.getEmail(),
                request.getPassword());

        String myToken = jwtProvider.generateToken(userDetails);
        JwtAuthResponse response = new JwtAuthResponse();

        response.setToken(myToken);

        return  new ResponseEntity<>(response , HttpStatus.OK);

    }

    private UserDetails authentic(String email , String password){
        UsernamePasswordAuthenticationToken userPass =
                new UsernamePasswordAuthenticationToken(email, password);
        Authentication authentication=
                authenticationManager.authenticate(userPass);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return userDetails;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
        System.out.println("--------------USER FROM ANGULAR-----------------");
        System.out.println(request.getEmail());
        System.out.println(request.getPassword());
        System.out.println(request.getFirstName());
        System.out.println(request.getLastName());

        authService.register(request);

        return ResponseEntity.ok("User register successfully"+" -" + request.getEmail());
    }

}
