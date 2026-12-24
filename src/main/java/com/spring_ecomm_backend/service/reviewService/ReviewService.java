package com.spring_ecomm_backend.service.reviewService;

import com.spring_ecomm_backend.dto.ReviewRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Review;
import com.spring_ecomm_backend.model.User;

import java.util.List;

public interface ReviewService {
    public Review createReview(ReviewRequest req, User user)throws ProductException;
    public List<Review> getALlReview(Long productId);
}
