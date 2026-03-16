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
        // 1. Khởi tạo Entity Cha
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setOrderDate(LocalDateTime.now());
        orderEntity.setStatus(OrderStatus.PENDING);

        double totalAmount = 0;
        List<OrderItemEntity> orderItems = new ArrayList<>();

        // 2. Xử lý danh sách món hàng
        for (OrderItemRequest itemReq : createOrderRequest.getOrderItems()) {
            // Dùng findById có sẵn của JpaRepository
            ProductEntity product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại với ID: " + itemReq.getProductId()));

            OrderItemEntity orderItemEntity = new OrderItemEntity();
            orderItemEntity.setId(orderEntity.getId());
            orderItemEntity.setProduct(product);
            orderItemEntity.setOrder(orderEntity); // Quan trọng: Liên kết ngược lại cha
            orderItemEntity.setQuantity(itemReq.getQuantity());
            orderItemEntity.setPrice(BigDecimal.valueOf(product.getPrice()));

            totalAmount += itemReq.getQuantity() * product.getPrice();
            orderItems.add(orderItemEntity);
        }

        // 3. Gán dữ liệu và Lưu vào Database
        orderEntity.setOrderItems(orderItems);
        orderEntity.setTotalAmount(BigDecimal.valueOf(totalAmount));

        // Nhờ CascadeType.ALL, lệnh save này sẽ lưu cả Order và OrderItems
        orderRepository.save(orderEntity);

        // 4. Mapping sang Response (Stream trên danh sách Entity vừa tạo)
        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(orderEntity.getId());
        System.out.println(orderEntity.getId());
        orderResponse.setOrderStatus(orderEntity.getStatus());
        orderResponse.setOrderDate(orderEntity.getOrderDate());
        orderResponse.setTotalAmount(orderEntity.getTotalAmount());

        List<OrderItemResponse> itemResponseList = orderItems.stream().map(itemEntity -> {
            OrderItemResponse itemRes = new OrderItemResponse();
            itemRes.setQuantity(itemEntity.getQuantity());
            itemRes.setPrice(itemEntity.getPrice());
            itemRes.setOrderId(orderEntity.getId());
            // Map thông tin Product chi tiết
            ProductResponse prodRes = new ProductResponse();
            prodRes.setId(itemEntity.getProduct().getId());
            prodRes.setName(itemEntity.getProduct().getName());
            prodRes.setPrice(itemEntity.getProduct().getPrice());

            if (itemEntity.getProduct().getCategory() != null) {
                prodRes.setCategoryName(itemEntity.getProduct().getCategory().getName());
            }

            itemRes.setProduct(prodRes);
            return itemRes;
        }).toList();

        orderResponse.setOrderItems(itemResponseList);
        return orderResponse;
    }


}
