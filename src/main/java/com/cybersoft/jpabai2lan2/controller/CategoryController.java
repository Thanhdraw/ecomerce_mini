package com.cybersoft.jpabai2lan2.controller;

import com.cybersoft.jpabai2lan2.dto.request.CreateCategoryRequest;
import com.cybersoft.jpabai2lan2.dto.request.UpdateCategoryRequest;
import com.cybersoft.jpabai2lan2.dto.response.CategoryResponse;
import com.cybersoft.jpabai2lan2.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;


    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAll() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @GetMapping("/search")
    public ResponseEntity<CategoryResponse> getCategorByName(@RequestParam String name) {
        return ResponseEntity.ok(categoryService.findByCategoryName(name));
    }

    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CreateCategoryRequest createCategoryRequest) {
        return ResponseEntity.ok(categoryService.createCategory(createCategoryRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable int id, @RequestBody UpdateCategoryRequest updateCategoryRequest) {
        return ResponseEntity.ok(categoryService.updateCategory(id, updateCategoryRequest));
    }

}
