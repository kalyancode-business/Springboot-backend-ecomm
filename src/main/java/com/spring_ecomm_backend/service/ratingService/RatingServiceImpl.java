package com.spring_ecomm_backend.service.ratingService;

import com.spring_ecomm_backend.dto.RatingRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Product;
import com.spring_ecomm_backend.model.Rating;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.RatingRepository;
import com.spring_ecomm_backend.service.productServices.ProductService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RatingServiceImpl implements RatingService{
    private RatingRepository ratingRepository;
    private ProductService productService;

    public RatingServiceImpl(RatingRepository ratingRepository, ProductService productService) {
        this.ratingRepository = ratingRepository;
        this.productService = productService;
    }

    @Override
    public Rating createRating(RatingRequest req, User user) throws ProductException {
        Product product = productService.findProductById(req.getProductId());

        Rating rating= new Rating();
        rating.setProduct(product);
        rating.setUser(user);
        rating.setRating(req.getRating());
        rating.setCreatedAt(LocalDateTime.now());
        return  ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getProductRating(Long productId) {
        return ratingRepository.getAllProductsRating(productId);
    }
}
