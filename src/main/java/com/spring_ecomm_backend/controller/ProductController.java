package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Product;
import com.spring_ecomm_backend.service.productServices.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;


    @GetMapping("/products")
    public ResponseEntity<Page<Product>> findProductsByCategory(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) List<String> color,
            @RequestParam(required = false) List<String> size,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice,
            @RequestParam(required = false) Integer minDiscount,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String stock,
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer pageSize) {


        Page<Product> page = productService.getAllProduct(
                category, color, size,
                minPrice, maxPrice, minDiscount,
                sort, stock,
                pageNumber, pageSize
        );

        return ResponseEntity.ok(page);
    }


    @GetMapping("/products/id/{productId}")
    public ResponseEntity<Product> findProductById(
            @PathVariable Long productId) throws ProductException {

        Product product = productService.findProductById(productId);

        return ResponseEntity.ok(product);
    }



}
