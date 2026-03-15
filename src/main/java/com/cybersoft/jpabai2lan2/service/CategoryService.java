package com.cybersoft.jpabai2lan2.service;


import com.cybersoft.jpabai2lan2.dto.request.CreateCategoryRequest;
import com.cybersoft.jpabai2lan2.dto.request.UpdateCategoryRequest;
import com.cybersoft.jpabai2lan2.dto.response.CategoryResponse;
import com.cybersoft.jpabai2lan2.dto.response.ProductResponse;
import com.cybersoft.jpabai2lan2.entity.CategoryEntity;
import com.cybersoft.jpabai2lan2.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> findAll() {
        List<CategoryEntity> categoryEntities = categoryRepository.findAllWithProduct();
        return categoryEntities.stream().map(categoryEntity -> {
            CategoryResponse categoryResponse = new CategoryResponse();
            categoryResponse.setId(categoryEntity.getId());
            categoryResponse.setName(categoryEntity.getName());
            List<ProductResponse> productResponseList = categoryEntity.getProducts().stream().map(productEntity -> {
                ProductResponse productResponse = new ProductResponse();
                productResponse.setId(productEntity.getId());
                productResponse.setName(productEntity.getName());
                productResponse.setPrice(productEntity.getPrice());
                productResponse.setCategoryName(categoryEntity.getName());
                return productResponse;
            }).toList();
            categoryResponse.setProducts(productResponseList);
            return categoryResponse;
        }).toList();
    }

    public CategoryResponse findByCategoryName(String categoryName) {
        CategoryEntity categoryEntities = categoryRepository.findByName(categoryName);
        CategoryResponse categoryResponse = new CategoryResponse();

        categoryResponse.setId(categoryEntities.getId());
        categoryResponse.setName(categoryEntities.getName());

        List<ProductResponse> productResponses = categoryEntities.getProducts().stream().map(productEntity -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity.getId());
            productResponse.setName(productEntity.getName());
            productResponse.setPrice(productEntity.getPrice());
            productResponse.setCategoryName(categoryEntities.getName());
            return productResponse;
        }).toList();
        categoryResponse.setProducts(productResponses);
        return categoryResponse;

    }

    public CategoryResponse createCategory(CreateCategoryRequest createCategoryRequest) {
        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setName(createCategoryRequest.getName());
        categoryRepository.save(categoryEntity);
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(categoryEntity.getId());
        categoryResponse.setName(categoryEntity.getName());
        return categoryResponse;
    }

    public CategoryResponse updateCategory(int id,UpdateCategoryRequest updateCategoryRequest) {
        CategoryEntity categoryEntity = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
        categoryEntity.setName(updateCategoryRequest.getName());
        categoryRepository.save(categoryEntity);
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(categoryEntity.getId());
        categoryResponse.setName(categoryEntity.getName());
        return categoryResponse;
    }

    public void deleteCategory(int id) {
        categoryRepository.deleteById(id);
    }

}
