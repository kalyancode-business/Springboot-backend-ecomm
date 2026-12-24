package com.spring_ecomm_backend.service.reviewService;

import com.spring_ecomm_backend.dto.ReviewRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Product;
import com.spring_ecomm_backend.model.Review;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.ProductRepository;
import com.spring_ecomm_backend.repository.ReviewRepository;
import com.spring_ecomm_backend.service.productServices.ProductService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
    private ReviewRepository reviewRepository;
    private ProductService productService;
    private ProductRepository productRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
                             ProductService productService , ProductRepository productRepository) {
        this.reviewRepository = reviewRepository;
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @Override
    public Review createReview(ReviewRequest req, User user) throws ProductException {
        Product product= productService.findProductById(req.getProductId());
        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setReview(req.getReview());
        review.setCreatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getALlReview(Long productId) {
        return List.of();
    }
}
