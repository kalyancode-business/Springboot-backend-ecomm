package com.spring_ecomm_backend.service.cartItemService;

import com.spring_ecomm_backend.exception.CartItemException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.Cart;
import com.spring_ecomm_backend.model.CartItem;
import com.spring_ecomm_backend.model.Product;

public interface CartItemService {

    public CartItem createCartItem(CartItem cartItem);
    public CartItem updatedCartItem(Long userId , Long id ,
                                    CartItem cartItem)throws CartItemException, UserException;
    public CartItem isCartItemExist(Cart cart, Product product , String size
            , Long userId);

    public void removeCartItem(Long userId , Long cartItemId ) throws CartItemException , UserException;

    public CartItem findCartItemById(Long cartItemId) throws CartItemException;


}