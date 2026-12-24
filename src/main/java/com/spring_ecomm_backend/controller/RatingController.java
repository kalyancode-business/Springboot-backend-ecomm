package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.dto.RatingRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.Rating;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.service.ratingService.RatingService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    @Autowired
    private UserService userService;

    @Autowired
    private RatingService ratingService;

    @PostMapping("/create")
    public ResponseEntity<Rating> createRating(
            @RequestBody RatingRequest req,
            @RequestHeader("Authorization") String jwt) throws UserException,
            ProductException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);

        Rating rating = ratingService.createRating(req, user.orElse(null));

        return ResponseEntity.status(HttpStatus.CREATED).body(rating);
    }

    @GetMapping("/product/{productId}/ratings")
    public ResponseEntity<List<Rating>> getProductRatings(
            @PathVariable Long productId,
            @RequestHeader("Authorization") String jwt) throws UserException, ProductException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);

        List<Rating> ratings = ratingService.getProductRating(productId);

        return ResponseEntity.ok(ratings);
    }




}
