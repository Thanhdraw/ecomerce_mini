package com.cybersoft.jpabai2lan2.repository;

import com.cybersoft.jpabai2lan2.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;


@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

    @Query("select p from ProductEntity p left join fetch p.category")
    List<ProductEntity> findAllProduct();

    @EntityGraph(attributePaths = {"category"})
    @Query("SELECT p FROM ProductEntity p")
    Page<ProductEntity> findAll(Pageable pageable);


    @EntityGraph(attributePaths = {"category"})
    @Query("select p from ProductEntity p where p.name like %:name%")
    List<ProductEntity> findByName(@Param("name") String name);


    List<ProductEntity> findByNameContaining(String name);

    List<ProductEntity> findByPriceGreaterThan(BigDecimal price);

    List<ProductEntity> findByCategoryId(Integer categoryId);

    List<ProductEntity> findByPriceBetween(BigDecimal price1, BigDecimal price2);

//    ProductEntity findById(Long orderId);
}
