package com.cybersoft.jpabai2lan2.repository;


import com.cybersoft.jpabai2lan2.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity,Integer> {

    @Query("select c from CategoryEntity c left join fetch c.products")
    List<CategoryEntity> findAllWithProduct();

    CategoryEntity findByName(String name);
}
