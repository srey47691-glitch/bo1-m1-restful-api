package kh.edu.istad.bo1m1restfulapi.service.impl;

import kh.edu.istad.bo1m1restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.CategoryResponse;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    void deleteCategory(UUID id);
    CategoryResponse createCategory(CategoryCreateRequest categoryCreateRequest);
    List<CategoryResponse> getAll();
    CategoryResponse getById(UUID id);
}
