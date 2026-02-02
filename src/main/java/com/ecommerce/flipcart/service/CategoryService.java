package com.ecommerce.flipcart.service;

import com.ecommerce.flipcart.Dto.request.CategoryRequest;
import com.ecommerce.flipcart.Dto.request.CategoryRequestDto;
import com.ecommerce.flipcart.Dto.response.CategoryResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);

    List<CategoryResponseDto> getAllCategories();

    CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto);

    void deleteCategory(Long id);

    CategoryResponseDto createCategory1(String name,
            String description,
            MultipartFile bannerImage);

    CategoryResponseDto createCategory2(CategoryRequest requestDto);

    CategoryResponseDto createCategory3(
            CategoryRequestDto requestDto,
            MultipartFile bannerImage);
}
