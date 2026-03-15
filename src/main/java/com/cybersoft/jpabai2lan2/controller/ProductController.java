package com.cybersoft.jpabai2lan2.controller;

import com.cybersoft.jpabai2lan2.dto.response.ProductResponse;
import com.cybersoft.jpabai2lan2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;


@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(productService.findAllProducts(page, size));
    }

    @GetMapping("/search")
    public ResponseEntity<?> findProductByName(@RequestParam String name) {
        return ResponseEntity.ok(productService.findByName(name));
    }

    @GetMapping("/contains")
    public ResponseEntity<?> findProductByNameContaining(@RequestParam String name) {
        return ResponseEntity.ok(productService.findByNameContaining(name));
    }

    @GetMapping("/price")
    public ResponseEntity<?> findProductByPrice(@RequestParam BigDecimal price) {
        return ResponseEntity.ok(productService.findByPriceGreaterThan(price));
    }

    @GetMapping("/pricebetween")
    public ResponseEntity<?> findProductByPriceBetween(@RequestParam BigDecimal price1, @RequestParam BigDecimal price2) {
        return ResponseEntity.ok(productService.findByPriceBetween(price1, price2));
    }


}
