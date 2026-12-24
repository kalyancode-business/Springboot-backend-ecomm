package com.spring_ecomm_backend.service.cartItemService;

import com.spring_ecomm_backend.exception.CartItemException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.Cart;
import com.spring_ecomm_backend.model.CartItem;
import com.spring_ecomm_backend.model.Product;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.CartItemRepository;
import com.spring_ecomm_backend.repository.CartRepository;
import com.spring_ecomm_backend.service.AuthService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartItemServiceImpl implements CartItemService{

    private CartItemRepository cartItemRepository;
    private AuthService authService;
    private CartRepository cartRepository;
    private UserService userService;

    public CartItemServiceImpl(CartItemRepository cartItemRepository,
                               AuthService authService,
                               CartRepository cartRepository ,
                               UserService userService) {
        this.cartItemRepository = cartItemRepository;
        this.authService = authService;
        this.cartRepository = cartRepository;
        this.userService= userService;
    }

    @Override
    public CartItem createCartItem(CartItem cartItem) {

        cartItem.setQuantity(1);
        cartItem.setPrice(Integer.valueOf(cartItem.getProduct().getPrice()) * cartItem.getQuantity());
        cartItem.setDiscountedPrice(Integer.valueOf(cartItem.getProduct().getDiscountedPrice()) * cartItem.getQuantity());

        CartItem createdCartItem = cartItemRepository.save(cartItem);
        return createdCartItem;
    }

    @Override
    public CartItem updatedCartItem(Long userId, Long id, CartItem cartItem) throws CartItemException, UserException {
        CartItem item = findCartItemById(id);
        User user =userService.findUserById(item.getUserId());
        if(user.getId().equals(userId)){
            item.setQuantity(cartItem.getQuantity());
            item.setPrice(item.getQuantity()* item.getPrice());
            item.setDiscountedPrice(Integer.valueOf(item.getProduct().getDiscountedPrice())*item.getQuantity());
        }
        return cartItemRepository.save(item);
    }

    @Override
    public CartItem isCartItemExist(Cart cart, Product product, String size, Long userId) {
        CartItem cartItem = cartItemRepository.isCartItemExist(cart ,
                product , size , userId);

        return cartItem;
    }

    @Override
    public void removeCartItem(Long userId, Long cartItemId) throws CartItemException, UserException {
        CartItem cartItem = findCartItemById(cartItemId);

        User userByIdFromCartItem =
                userService.findUserById(cartItem.getUserId());

        User userByIdFromReq = userService.findUserById(userId);

        if (userByIdFromCartItem.getId().equals(userByIdFromReq.getId())){
            cartItemRepository.deleteById(cartItemId);
        }else {
            throw new UserException("you can't remove another user item");
        }
    }

    @Override
    public CartItem findCartItemById(Long cartItemId) throws CartItemException {
        Optional<CartItem> opt = cartItemRepository.findById(cartItemId);
        if (opt.isPresent()){
            return  opt.get();
        }
        throw  new CartItemException("cart Item not found with this id");
    }
}
