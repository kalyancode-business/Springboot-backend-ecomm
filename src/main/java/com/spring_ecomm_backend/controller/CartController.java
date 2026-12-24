package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.dto.AddItemCartRequest;
import com.spring_ecomm_backend.dto.ApiResponse;
import com.spring_ecomm_backend.exception.CartItemException;
import com.spring_ecomm_backend.exception.ProductException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.Cart;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.service.cartItemService.CartItemService;
import com.spring_ecomm_backend.service.cartService.CartService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @Autowired
    private CartItemService cartItemService;

    @GetMapping("/")
    public ResponseEntity<Cart> findUserCart(@RequestHeader("Authorization")String jwt)throws UserException{
        Optional<User> user = userService.findUserProfileByJwt(jwt);

        Cart cart = cartService.findUserCart(user.get().getId());
        return  new ResponseEntity<Cart>(cart, HttpStatus.OK);

    }

    @PutMapping("/add")
    public ResponseEntity<ApiResponse> addItemToCart(
            @RequestBody AddItemCartRequest req,
            @RequestHeader("Authorization") String jwt) throws UserException,
            ProductException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);

        cartService.addCartItem(user.get().getId(), req);

        ApiResponse res = new ApiResponse();
        res.setMessage("item added to cart");
        res.setStatus(true);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

   // your service implementation

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<String> removeCartItem(
            @PathVariable Long cartItemId,
            @RequestHeader("Authorization") String jwt)   // get logged-in user details
            throws CartItemException, UserException {

                Optional<User> user = userService.findUserProfileByJwt(jwt);

                Long userId = user.get().getId();

                cartItemService.removeCartItem(userId, cartItemId);
                return ResponseEntity.ok("Cart item removed successfully");
    }



}
