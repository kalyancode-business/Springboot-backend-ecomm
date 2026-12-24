package com.spring_ecomm_backend.service.productServices;

import com.spring_ecomm_backend.dto.CreateProductRequestDto;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Product;

import org.springframework.data.domain.Page;

import java.util.List;


public interface ProductService {

    public Product createProduct(CreateProductRequestDto requestDto);

    public String deleteProduct(Long productId)throws ProductException;

    public List<Product> findALlProducts();

    public Product updateProduct(Long productId ,
                                 Product req )throws  ProductException;

    public Product findProductById(Long id) throws ProductException;

    public List<Product> findProductByCategory(String category);

    public Page<Product> getAllProduct(String category ,
                                       List<String> colors,
                                       List<String> size,
                                       Integer minPrice,
                                       Integer maxPrice ,
                                       Integer minDiscount,
                                       String sort,
                                       String stock,
                                       Integer pageNumber,
                                       Integer pageSize
                                       );


}
