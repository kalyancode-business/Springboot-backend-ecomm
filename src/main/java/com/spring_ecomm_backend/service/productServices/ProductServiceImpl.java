package com.spring_ecomm_backend.service.productServices;

import com.spring_ecomm_backend.dto.CreateProductRequestDto;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Category;
import com.spring_ecomm_backend.model.Product;
import com.spring_ecomm_backend.repository.CategoryRepository;
import com.spring_ecomm_backend.repository.ProductRepository;
import com.spring_ecomm_backend.service.AuthService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {


    private ProductRepository productRepository;
    private AuthService authService;
    private CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, AuthService authService, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.authService = authService;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product createProduct(CreateProductRequestDto requestDto) {

        Category topLevel=
                categoryRepository.findByName(requestDto.getTopLevelCategory());


        if(topLevel == null){
            Category topLevelCategory= new Category();
            topLevelCategory.setName(requestDto.getTopLevelCategory());
            topLevelCategory.setLevel(1);
            topLevel= categoryRepository.save(topLevelCategory);
        }


        Category secondLevel=
                categoryRepository.findByNameAndParent(requestDto.getSecondLevelCategory(), topLevel.getName());


        if(secondLevel == null){
            Category  secondLevelCategory= new Category();
            secondLevelCategory.setName(requestDto.getSecondLevelCategory());
            secondLevelCategory.setParentCategory(topLevel);
            secondLevelCategory.setLevel(2);
            secondLevel =categoryRepository.save(secondLevelCategory);
        }


        Category thirdLevel=
                categoryRepository.findByNameAndParent(requestDto.getThridLevelCategory(),
                        secondLevel.getName());



        if(thirdLevel == null){
            Category  thridLevelCategory= new Category();
            thridLevelCategory.setName(requestDto.getThridLevelCategory());
            thridLevelCategory.setParentCategory(secondLevel);
            thridLevelCategory.setLevel(3);
            thirdLevel= categoryRepository.save(thridLevelCategory);
        }

        Product product = new Product();

        product.setTitle(requestDto.getTitle());
        product.setColor(requestDto.getColor());
        product.setDescription(requestDto.getDescription());
        product.setDiscountedPrice(requestDto.getDiscountedPrice());
        product.setDiscountPercent(requestDto.getDiscountPercent());
        product.setImageUrl(requestDto.getImageUrl());
        product.setBrand(requestDto.getBrand());
        product.setPrice(requestDto.getPrice());
        product.setSizes(requestDto.getSize());
        product.setQuantity(requestDto.getQuantity());
        product.setCategory(thirdLevel);
        product.setCreatedAt(LocalDateTime.now());

        Product savedProduct= productRepository.save(product);
        return savedProduct;
    }

    @Override
    public String deleteProduct(Long productId) throws ProductException {
        Product product = findProductById(productId);
        product.getSizes().clear();
        productRepository.deleteById(productId);
        return "Product deleted Successfully";
    }

    @Override
    public List<Product> findALlProducts() {
        List<Product> allproducts = productRepository.findAll();
        return allproducts;
    }

    @Override
    public Product updateProduct(Long productId , Product req) throws ProductException {
        Product product = findProductById(productId);
        if((req.getQuantity()) !=0){
            product.setQuantity(req.getQuantity());
        }
        return null;
    }

    @Override
    public Product findProductById(Long id) throws ProductException {
        Optional<Product> opt= productRepository.findById(id);
        if(opt.isPresent()){
            return opt.get();
        }
        throw  new ProductException("product not found");
    }


    @Override
    public List<Product> findProductByCategory(String category) {
        return List.of();
    }

    @Override
    public Page<Product> getAllProduct(
            String category,
            List<String> color,
            List<String> size,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort,
            String stock,
            Integer pageNumber,
            Integer pageSize) {


        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        List<Product> products = productRepository.filterProducts(category,
                minPrice , maxPrice , minDiscount, sort);

        if(color != null && !color.isEmpty()){
            products=
                    products.stream().
                            filter(p-> color.stream().anyMatch(c->c.equalsIgnoreCase(p.getColor()))).
                            collect(Collectors.toList());
        }


        if(stock!= null &&  !stock.isEmpty()){
            if(stock.equals("in_stock")){
                products =
                        products.stream().filter(p->p.getQuantity()>0).collect(Collectors.toList());
            }else if(stock.equals("in_stock")){
                products=products.stream().filter(p->p.getQuantity()<1).collect(Collectors.toList());

            }
        }

        int startIndex = (int) pageable.getOffset();
        int endIndex =Math.min(startIndex + pageable.getPageSize(),
                products.size());
        List<Product> pageContent = products.subList(startIndex, endIndex);

        Page<Product> filteredProducts = new PageImpl<>(pageContent, pageable
                , products.size());

        return filteredProducts;
    }


}
