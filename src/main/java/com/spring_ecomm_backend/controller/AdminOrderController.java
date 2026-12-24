package com.spring_ecomm_backend.controller;

import com.spring_ecomm_backend.dto.ApiResponse;
import com.spring_ecomm_backend.exception.OrderException;
import com.spring_ecomm_backend.model.Order;
import com.spring_ecomm_backend.service.orderService.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders")
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/")
    public ResponseEntity<List<Order>> getALlOrdersHandler(){
        List<Order> orders = orderService.getAllOrders();
        return  new ResponseEntity<List<Order>>(orders , HttpStatus.ACCEPTED);
    }

    @PutMapping("/{orderId}/confirmed")
    public ResponseEntity<Order>  confirmOrderHandler(@PathVariable Long orderId ,@RequestHeader("Authorization") String jwt)throws OrderException{
        Order order = orderService.confirmedOrder(orderId);
        return  new ResponseEntity<>(order, HttpStatus.OK);
    }

    @PutMapping("/{orderId}/ship")
    public ResponseEntity<Order> shippedOrderHandler(@PathVariable Long orderId ,@RequestHeader ("Authorization") String jwt)throws  OrderException{
        Order order = orderService.shippedOrder(orderId);
        return  new ResponseEntity<>(order, HttpStatus.OK);
    }

    @PutMapping("/{orderId}/deliver")
    public ResponseEntity<Order> DeliverOrderHandler(
            @PathVariable Long orderId,
            @RequestHeader("Authorization") String jwt) throws OrderException {

        Order order = orderService.deliveredOrder(orderId);

        return new ResponseEntity<>(order, HttpStatus.OK);
    }


    @DeleteMapping("/{orderId}/delete")
    public ResponseEntity<ApiResponse> DeleteOrderHandler(
            @PathVariable Long orderId,
            @RequestHeader("Authorization") String jwt) throws OrderException {

        orderService.deleteOrder(orderId);

        ApiResponse res = new ApiResponse();
        res.setMessage("order deleted successfully");
        res.setStatus(true);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }


}
