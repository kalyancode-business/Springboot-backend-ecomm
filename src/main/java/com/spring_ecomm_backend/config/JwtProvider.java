package com.spring_ecomm_backend.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class JwtProvider {
    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
        byte[] keyBytes = jwtSecretKey.getBytes(StandardCharsets.UTF_8);
        return  Keys.hmacShaKeyFor(keyBytes);
    }

    // Generate Token ------------------------
    public String generateToken(UserDetails userDetails){

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        String token = Jwts.builder()
                .claim("role", roles)
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+ 1000*60*60*24))
                .signWith(getSecretKey())
                .compact();
        return  token;
    }

    private Jws<Claims> getAllClaimsFromToken(String token){
        JwtParserBuilder parser = Jwts.parser();
        Jws<Claims> claims =
                parser.verifyWith(getSecretKey()).build().parseSignedClaims(token);
        return  claims;
    }

    // get Email from Token
    public  String getEmailFromToken(String token){
        return  getAllClaimsFromToken(token).getPayload().getSubject();
    }

    // IsToken Expired
    public  boolean isExpired(String token){
        Date expiration = getAllClaimsFromToken(token).getPayload().getExpiration();
        return  expiration.before(new Date());
    }

}
