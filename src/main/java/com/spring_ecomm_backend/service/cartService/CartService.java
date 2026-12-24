package com.spring_ecomm_backend.service.cartService;

import com.spring_ecomm_backend.dto.AddItemCartRequest;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.model.Cart;
import com.spring_ecomm_backend.model.CartItem;
import com.spring_ecomm_backend.model.User;

public interface CartService {

    public Cart createCart(User user);

    public String addCartItem(Long userId ,
                              AddItemCartRequest request)throws ProductException;
    public Cart findUserCart(Long userId);
}
