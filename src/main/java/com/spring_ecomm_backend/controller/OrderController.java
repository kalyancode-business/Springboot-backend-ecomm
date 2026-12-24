package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.exception.OrderException;
import com.spring_ecomm_backend.exception.UserException;
import com.spring_ecomm_backend.model.Address;
import com.spring_ecomm_backend.model.Order;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.service.orderService.OrderService;
import com.spring_ecomm_backend.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<Order> createOrder(
            @RequestBody Address shippingAddress,
            @RequestHeader("Authorization") String jwt) throws UserException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);

        Order order = orderService.createOrder(user.orElse(null), shippingAddress);

        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    @GetMapping("/user")
    public ResponseEntity<List<Order>> getUserOrderHistory(
            @RequestHeader("Authorization") String jwt) throws UserException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);
        List<Order> orders = orderService.usersOrderHistory(user.get().getId());

        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long orderId,
            @RequestHeader("Authorization") String jwt) throws UserException, OrderException {

        Optional<User> user = userService.findUserProfileByJwt(jwt);
        Order order = orderService.findOrderById(orderId);

        return ResponseEntity.ok(order);
    }

}
