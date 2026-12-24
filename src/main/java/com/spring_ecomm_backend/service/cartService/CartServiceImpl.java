package com.spring_ecomm_backend.service.cartService;

import com.spring_ecomm_backend.dto.AddItemCartRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Cart;
import com.spring_ecomm_backend.model.CartItem;
import com.spring_ecomm_backend.model.Product;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.CartItemRepository;
import com.spring_ecomm_backend.repository.CartRepository;
import com.spring_ecomm_backend.service.cartItemService.CartItemService;
import com.spring_ecomm_backend.service.productServices.ProductService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService{

    private CartRepository cartRepository;
    private CartItemService cartItemService;
    private UserService userService;
    private ProductService productService;

    public CartServiceImpl(CartRepository cartRepository, CartItemService cartItemService, UserService userService, ProductService productService) {
        this.cartRepository = cartRepository;
        this.cartItemService = cartItemService;
        this.userService = userService;
        this.productService = productService;
    }

    @Override
    public Cart createCart(User user) {
        Cart cart = new Cart();
        cart.setUser(user);
        return cartRepository.save(cart);
    }

    @Override
    public String addCartItem(Long userId, AddItemCartRequest request) throws ProductException {


        Cart cart = cartRepository.findByUserId(userId);
        System.out.println(cart.getId());
        Product product =
                productService.findProductById(request.getProductId());

        CartItem isPresent = cartItemService.isCartItemExist(cart , product ,
                request.getSize() , userId);

        if(isPresent == null){
            CartItem cartItem = new CartItem();
            System.out.println();
            cartItem.setProduct(product);
            cartItem.setCart(cart);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setUserId(userId);
            int price = request.getQuantity()*Integer.valueOf(product.getDiscountedPrice());
            cartItem.setPrice(price);
            cartItem.setSize(request.getSize());
            cartItemService.createCartItem(cartItem);

        }
        return "Item add to cart";
    }

    @Override
    public Cart findUserCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId);
        int totalPrice=0;
        int totalDiscountPrice=0;
        int totalItem=0;

        for(CartItem cartItem :cart.getCartItems() ){
            totalPrice =totalPrice + cartItem.getPrice();
            totalDiscountPrice =
                    totalDiscountPrice + cartItem.getDiscountedPrice();
            totalItem = totalItem + cartItem.getQuantity();

        }

        cart.setTotalDiscountPrice(totalDiscountPrice);
        cart.setTotalItem(totalItem);
        cart.setTotalPrice(totalPrice);
        cart.setDiscount(totalPrice-totalDiscountPrice);


        return cartRepository.save(cart);
    }
}
