package com.spring_ecomm_backend.service.ratingService;

import com.spring_ecomm_backend.dto.RatingRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Rating;
import com.spring_ecomm_backend.model.User;

import java.util.List;

public interface RatingService {
    public Rating createRating(RatingRequest req,
                               User user)throws ProductException;

    public List<Rating> getProductRating(Long productId);
}
