package com.cybersoft.jpabai2lan2.service;


import com.cybersoft.jpabai2lan2.dto.response.ProductResponse;
import com.cybersoft.jpabai2lan2.entity.ProductEntity;
import com.cybersoft.jpabai2lan2.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public Page<ProductResponse> findAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductEntity> products = productRepository.findAll(pageable);
        return products.map(productEntity -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity.getId());
            productResponse.setName(productEntity.getName());
            productResponse.setPrice(productEntity.getPrice());
            productResponse.setCategoryName(productEntity.getCategory().getName());
            return productResponse;
        });
    }

    public List<ProductResponse> findByName(String name) {
        List<ProductEntity> productEntity = productRepository.findByName(name);

        return productEntity.stream().map(productEntity1 -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity1.getId());
            productResponse.setName(productEntity1.getName());
            productResponse.setPrice(productEntity1.getPrice());
            productResponse.setCategoryName(productEntity1.getCategory().getName());
            return productResponse;
        }).toList();
    }

    public List<ProductResponse> findByNameContaining(String name) {

        List<ProductEntity> productEntities = productRepository.findByNameContaining(name);

        return productEntities.stream().map(productEntity -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity.getId());
            productResponse.setName(productEntity.getName());
            productResponse.setPrice(productEntity.getPrice());
            productResponse.setCategoryName(productEntity.getCategory().getName());
            return productResponse;
        }).toList();
    }

    public List<ProductResponse> findByPriceGreaterThan(BigDecimal price) {
        List<ProductEntity> productEntity = productRepository.findByPriceGreaterThan(price);
        return productEntity.stream().map(productEntity1 -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity1.getId());
            productResponse.setName(productEntity1.getName());
            productResponse.setPrice(productEntity1.getPrice());
            productResponse.setCategoryName(productEntity1.getCategory().getName());
            return productResponse;

        }).toList();
    }

    public List<ProductResponse> findByPriceBetween(BigDecimal price1, BigDecimal price2) {
        List<ProductEntity> productEntity = productRepository.findByPriceBetween(price1, price2);
        return productEntity.stream().map(productEntity1 -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity1.getId());
            productResponse.setName(productEntity1.getName());
            productResponse.setPrice(productEntity1.getPrice());
            productResponse.setCategoryName(productEntity1.getCategory().getName());
            return productResponse;
        }).toList();
    }

}
