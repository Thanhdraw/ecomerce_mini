package com.cybersoft.jpabai2lan2.entity;

import com.cybersoft.jpabai2lan2.Enum.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    //    orphanRemoval là xóa item đó khỏi List<OrderItemEntity> xóa sách nó luôn
    //    Món hàng này bị đuổi ra khỏi Đơn hàng, mà nó không thể sống thiếu Đơn hàng được
    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<OrderItemEntity> orderItems;


}
