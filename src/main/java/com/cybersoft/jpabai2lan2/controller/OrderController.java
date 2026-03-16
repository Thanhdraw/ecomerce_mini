package com.cybersoft.jpabai2lan2.controller;

import com.cybersoft.jpabai2lan2.dto.request.CreateOrderRequest;
import com.cybersoft.jpabai2lan2.entity.OrderEntity;
import com.cybersoft.jpabai2lan2.repository.OrderRepository;
import com.cybersoft.jpabai2lan2.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;


    @GetMapping
    public ResponseEntity<?> findAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(orderService.findAllOrders(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findByOrderId(id));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateOrderRequest createOrderRequest) {
        return ResponseEntity.ok(orderService.createOrder(createOrderRequest));
    }
}
