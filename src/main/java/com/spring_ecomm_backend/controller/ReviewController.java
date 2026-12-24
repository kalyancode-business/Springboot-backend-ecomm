package com.spring_ecomm_backend.controller;


import com.spring_ecomm_backend.dto.ReviewRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.Review;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.service.reviewService.ReviewService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<Review> createReview(
            @RequestBody ReviewRequest req,
            @RequestHeader("Authorization") String jwt) throws UserException,
            ProductException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);
            Review review = reviewService.createReview(req,
                    user.orElseThrow(()-> new RuntimeException("User not found")));
            return ResponseEntity.status(HttpStatus.CREATED).body(review);

    }

    @GetMapping("/product/{productId}/reviews")
    public ResponseEntity<List<Review>> getProductReviews(
            @PathVariable Long productId) throws ProductException {

        List<Review> reviews = reviewService.getALlReview(productId);

        return ResponseEntity.ok(reviews);
    }




}
