package com.cybersoft.jpabai2lan2.service;


import com.cybersoft.jpabai2lan2.Enum.OrderStatus;
import com.cybersoft.jpabai2lan2.dto.request.CreateOrderRequest;
import com.cybersoft.jpabai2lan2.dto.request.OrderItemRequest;
import com.cybersoft.jpabai2lan2.dto.response.OrderItemResponse;
import com.cybersoft.jpabai2lan2.dto.response.OrderResponse;
import com.cybersoft.jpabai2lan2.dto.response.ProductResponse;
import com.cybersoft.jpabai2lan2.entity.OrderEntity;
import com.cybersoft.jpabai2lan2.entity.OrderItemEntity;
import com.cybersoft.jpabai2lan2.entity.ProductEntity;
import com.cybersoft.jpabai2lan2.repository.OrderRepository;
import com.cybersoft.jpabai2lan2.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public Page<OrderResponse> findAllOrders(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderEntity> orders = orderRepository.findAll(pageable);
        return orders.map(orderEntity -> {
            OrderResponse orderResponse = new OrderResponse();
            orderResponse.setId(orderEntity.getId());
            orderResponse.setOrderStatus(orderEntity.getStatus());
            orderResponse.setOrderDate(orderEntity.getOrderDate());
            orderResponse.setTotalAmount(orderEntity.getTotalAmount());

            List<OrderItemResponse> orderItems = orderEntity.getOrderItems().stream().map(orderItemEntity -> {
                OrderItemResponse orderItemResponse = new OrderItemResponse();
                orderItemResponse.setOrderId(orderEntity.getId());
                orderItemResponse.setPrice(orderItemEntity.getPrice());
                orderItemResponse.setQuantity(orderItemEntity.getQuantity());
                ProductResponse productResponse = new ProductResponse();
                productResponse.setId(orderItemEntity.getProduct().getId());
                productResponse.setName(orderItemEntity.getProduct().getName());
                productResponse.setPrice(orderItemEntity.getProduct().getPrice());
                productResponse.setCategoryName(orderItemEntity.getProduct().getCategory().getName());
                orderItemResponse.setProduct(productResponse);
                return orderItemResponse;

            }).toList();
            orderResponse.setOrderItems(orderItems);
            return orderResponse;
        });
    }

    public Optional<OrderResponse> findByOrderId(Long orderId) {
        Optional<OrderEntity> orderEntity = orderRepository.findById(orderId);
        if (orderEntity.isPresent()) {
            OrderEntity order = orderEntity.get();
            OrderResponse orderResponse = new OrderResponse();
            orderResponse.setId(orderEntity.get().getId());
            orderResponse.setOrderStatus(orderEntity.get().getStatus());
            orderResponse.setOrderDate(orderEntity.get().getOrderDate());
            orderResponse.setTotalAmount(orderEntity.get().getTotalAmount());
            List<OrderItemResponse> orderItems = order.getOrderItems().stream().map(orderItemEntity -> {
                OrderItemResponse orderItemResponse = new OrderItemResponse();
                orderItemResponse.setOrderId(orderEntity.get().getId());
                orderItemResponse.setPrice(orderItemEntity.getPrice());
                orderItemResponse.setQuantity(orderItemEntity.getQuantity());
                ProductResponse productResponse = new ProductResponse();
                productResponse.setId(orderItemEntity.getProduct().getId());
                productResponse.setName(orderItemEntity.getProduct().getName());
                productResponse.setPrice(orderItemEntity.getProduct().getPrice());
                productResponse.setCategoryName(orderItemEntity.getProduct().getCategory().getName());
                orderItemResponse.setProduct(productResponse);
                return orderItemResponse;
            }).toList();
            orderResponse.setOrderItems(orderItems);
            return Optional.of(orderResponse);
        }
        return Optional.empty();
    }


    @Transactional
    public OrderResponse createOrder(CreateOrderRequest createOrderRequest) {
        OrderEntity orderEntity  = new OrderEntity();
        orderEntity.setStatus(OrderStatus.PENDING);
        orderEntity.setOrderDate(LocalDateTime.now());
        double totalAmout = 0;
        List<OrderItemEntity> orderItems = new ArrayList<>();
        for (OrderItemRequest orderItemRequest : createOrderRequest.getOrderItems()) {
            OrderItemEntity orderItemEntity = new OrderItemEntity();
            ProductEntity productEntity = productRepository.findById(orderItemRequest.getProductId()).orElseThrow(()->new RuntimeException("Product not found"));
            orderItemEntity.setProduct(productEntity);
            orderItemEntity.setQuantity(orderItemRequest.getQuantity());
            orderItemEntity.setPrice(BigDecimal.valueOf(productEntity.getPrice()));
            orderItemEntity.setOrder(orderEntity);
            if(productEntity.getStock() < orderItemRequest.getQuantity()){
                throw new RuntimeException("Sản phẩm"+ productEntity.getName() + " không đủ");
            }
            productEntity.setStock(productEntity.getStock() - orderItemRequest.getQuantity());
            totalAmout += orderItemRequest.getQuantity() *  productEntity.getPrice();
            orderItems.add(orderItemEntity);
        }
        orderEntity.setOrderItems(orderItems);
        orderEntity.setTotalAmount(BigDecimal.valueOf(totalAmout));
        orderRepository.save(orderEntity);
        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(orderEntity.getId());
        orderResponse.setOrderStatus(orderEntity.getStatus());
        orderResponse.setOrderDate(orderEntity.getOrderDate());
        orderResponse.setTotalAmount(orderEntity.getTotalAmount());
        List<OrderItemResponse> orderItemResponseList = orderEntity.getOrderItems().stream().map(orderItemEntity -> {
            OrderItemResponse orderItemResponse = new OrderItemResponse();
            orderItemResponse.setOrderId(orderEntity.getId());
            orderItemResponse.setPrice(orderItemEntity.getPrice());
            orderItemResponse.setQuantity(orderItemEntity.getQuantity());
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(orderItemEntity.getProduct().getId());
            productResponse.setName(orderItemEntity.getProduct().getName());
            productResponse.setPrice(orderItemEntity.getProduct().getPrice());
            productResponse.setCategoryName(orderItemEntity.getProduct().getCategory().getName());
            orderItemResponse.setProduct(productResponse);
            return orderItemResponse;
        }).toList();
        orderResponse.setOrderItems(orderItemResponseList);
        return orderResponse;
    }


}
