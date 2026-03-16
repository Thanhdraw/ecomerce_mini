package com.cybersoft.jpabai2lan2.repository;

import com.cybersoft.jpabai2lan2.entity.OrderEntity;
import org.hibernate.query.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    @EntityGraph(attributePaths = {"orderItems"})
    List<OrderEntity> findAll();

//    @EntityGraph(attributePaths = {"orderItems", "orderItems.product", "orderItems.product.category"})
    @Query("SELECT DISTINCT o FROM OrderEntity o " +
        "LEFT JOIN FETCH o.orderItems oi " +
        "LEFT JOIN FETCH oi.product p " +
        "LEFT JOIN FETCH p.category c")
    Page<OrderEntity> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"orderItems", "orderItems.product", "orderItems.product.category"})
    Optional<OrderEntity> findById(Long orderId);



}
