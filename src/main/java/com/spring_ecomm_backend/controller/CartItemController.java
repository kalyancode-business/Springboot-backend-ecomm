package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.exception.CartItemException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.CartItem;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.service.cartItemService.CartItemService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class CartItemController {

    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private UserService userService;

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<String> updateCartItem(
            @PathVariable Long cartItemId,
            @RequestBody Map<String, Integer> request,
            @RequestHeader("Authorization") String jwt) throws UserException, CartItemException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);

        CartItem cartItem = cartItemService.findCartItemById(cartItemId);
        cartItem.setQuantity(request.get("quantity"));

        cartItemService.updatedCartItem(user.get().getId(), cartItemId, cartItem);

        return ResponseEntity.ok("Cart item updated");
    }
}