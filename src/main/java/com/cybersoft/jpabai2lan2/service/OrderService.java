package com.cybersoft.jpabai2lan2.service;


import com.cybersoft.jpabai2lan2.dto.response.OrderItemResponse;
import com.cybersoft.jpabai2lan2.dto.response.OrderResponse;
import com.cybersoft.jpabai2lan2.dto.response.ProductResponse;
import com.cybersoft.jpabai2lan2.entity.OrderEntity;
import com.cybersoft.jpabai2lan2.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Page<OrderResponse> findAllOrders(int page , int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderEntity> orders = orderRepository.findAll(pageable);
        return orders.map(orderEntity -> {
            OrderResponse orderResponse = new OrderResponse();
            orderResponse.setId(orderEntity.getId());
            orderResponse.setOrderStatus(orderEntity.getStatus());
            orderResponse.setOrderDate(orderEntity.getOrderDate());
            orderResponse.setTotalAmount(orderEntity.getTotalAmount());
            List<OrderItemResponse> itemResponses = orderEntity.getOrderItems().stream().map(orderItemEntity -> {
                OrderItemResponse orderItemResponse = new OrderItemResponse();
                orderItemResponse.setOrderId(orderEntity.getId());
                orderItemResponse.setQuantity(orderItemEntity.getQuantity());
                orderItemResponse.setPrice(orderItemEntity.getPrice());
                ProductResponse productResponse = new ProductResponse();
                productResponse.setId(orderItemEntity.getProduct().getId());
                productResponse.setName(orderItemEntity.getProduct().getName());
                productResponse.setPrice(orderItemEntity.getProduct().getPrice());
                productResponse.setCategoryName(orderItemEntity.getProduct().getCategory().getName());
                orderItemResponse.setProduct(productResponse);
                return orderItemResponse;
            }).toList();
            orderResponse.setOrderItems(itemResponses);
            return orderResponse;
        });
    }
}
