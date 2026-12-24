package com.spring_ecomm_backend.config;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtProvider jwtProvider;

    @Autowired
    private UserDetailSecurityService userDetailSecurityService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String headerToken = request.getHeader("Authorization" );


        if(headerToken != null && headerToken.startsWith("Bearer")){
            headerToken.substring(7);

            String token = headerToken.split("Bearer ")[1];


            boolean isExpired = jwtProvider.isExpired(token);
            System.out.println(isExpired);
            if (!isExpired){
                String email = jwtProvider.getEmailFromToken(token);

                 if(email != null && SecurityContextHolder.getContext().getAuthentication()== null){

                     UserDetails userDetails =
                             userDetailSecurityService.loadUserByUsername(email);

                     if(userDetails!= null){
                         UsernamePasswordAuthenticationToken usernamePasswordAuth = new UsernamePasswordAuthenticationToken(
                                 userDetails , token,
                                 userDetails.getAuthorities()
                         );
                         SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuth);
                     }

                 }else {
                     System.out.println("Username not found .....");

                 }
            }else {
                System.out.println("Your token has Expired....");
            }

        }else{
            System.out.println("Your Token is not Authorized....");
        }
        filterChain.doFilter(request, response);
    }
}
