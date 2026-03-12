package com.mukesh.spfm.controller;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.entity.Category;
import com.mukesh.spfm.exception.ResourceNotFoundException;
import com.mukesh.spfm.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;

    // ==============================
    // ADD CATEGORY (ADMIN ONLY)
    // ==============================
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<Category> addCategory(
            @RequestParam String name) {

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new RuntimeException("Category already exists");
        }

        Category category = Category.builder()
                .name(name.trim())
                .build();

        Category savedCategory = categoryRepository.save(category);

        return ApiResponse.<Category>builder()
                .success(true)
                .message("Category added successfully")
                .data(savedCategory)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ==============================
    // GET ALL CATEGORIES
    // ==============================
    @GetMapping
    public ApiResponse<List<Category>> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        return ApiResponse.<List<Category>>builder()
                .success(true)
                .message("Categories fetched successfully")
                .data(categories)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // ==============================
    // DELETE CATEGORY (ADMIN ONLY)
    // ==============================
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteCategory(
            @PathVariable Long id) {

        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found");
        }

        categoryRepository.deleteById(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Category deleted successfully")
                .data("Deleted category id: " + id)
                .timestamp(LocalDateTime.now())
                .build();
    }
}