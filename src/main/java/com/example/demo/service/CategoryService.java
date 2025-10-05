package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.demo.entity.Category;

public interface CategoryService {
	Category save(Category c);
    Optional<Category> findById(Integer id);
    void deleteById(Integer id);
    List<Category> findAll();  // cho màn list không phân trang

    // Phân trang + tìm kiếm
    Page<Category> findAll(Pageable pageable);
    Page<Category> findByCategoryNameContaining(String name, Pageable pageable);
}
