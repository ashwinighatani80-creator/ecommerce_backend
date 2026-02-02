package com.ecommerce.flipcart.service.Impl;

import com.ecommerce.flipcart.Dto.request.CategoryRequest;
import com.ecommerce.flipcart.Dto.request.CategoryRequestDto;
import com.ecommerce.flipcart.Dto.response.CategoryResponseDto;
import com.ecommerce.flipcart.entity.Category;
import com.ecommerce.flipcart.exception.ResourceNotFoundException;
import com.ecommerce.flipcart.repository.CategoryRepository;
import com.ecommerce.flipcart.service.CategoryService;
import com.ecommerce.flipcart.storage.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private StorageService storageService;

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        //        DTO → Entity
        Category category = new Category();
        category.setCategoryName(categoryRequestDto.getCategoryName());
       category.setDescription(categoryRequestDto.getDescription());
       category.setImageUrl(categoryRequestDto.getImageUrl());
        // Save
        Category savedCategory = categoryRepository.save(category);

        // Entity → Response DTO
        CategoryResponseDto response = new CategoryResponseDto();
        response.setId(savedCategory.getPkCategoryId());
        response.setCategoryName(savedCategory.getCategoryName());
        response.setImageUrl(savedCategory.getImageUrl());
        response.setDescription(savedCategory.getDescription());

        return response;
    }


    @Override
    public List<CategoryResponseDto>getAllCategories() {

        List<Category> categoryList = categoryRepository.findAll();
        List<CategoryResponseDto> responseList = new ArrayList<>();

        for (Category category : categoryList) {
            CategoryResponseDto response = new CategoryResponseDto();
            response.setId(category.getPkCategoryId());
            response.setCategoryName(category.getCategoryName());
            response.setImageUrl(category.getImageUrl());
            response.setDescription(category.getDescription());
            responseList.add(response);

        }

        return responseList;
    }


    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto) {

        //Find existing category
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found with id " + id)
                );

        //  Update fields if not null
        if (categoryRequestDto.getCategoryName() != null) {
            existing.setCategoryName(categoryRequestDto.getCategoryName());
        }


        //  Save updated category
        Category updatedCategory = categoryRepository.save(existing);

        //  Entity → Response DTO
        CategoryResponseDto response = new CategoryResponseDto();
        response.setId(updatedCategory.getPkCategoryId());
        response.setCategoryName(updatedCategory.getCategoryName());

        return response;
    }
    @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found with id " + id)
                );

        categoryRepository.delete(category);
    }

    // METHOD 1 : RequestParam based
    @Override
    public CategoryResponseDto createCategory1(
            String name,
            String description,
            MultipartFile bannerImage) {

        String fileUrl = storageService.store(bannerImage);

        Category category = new Category();

        category.setCategoryName(name);
        category.setDescription(description);
        category.setImageUrl(fileUrl);

        Category savedCategory = categoryRepository.save(category);

        return mapToResponseDto(savedCategory);
    }


    // METHOD 2 : ModelAttribute based
    @Override
    public CategoryResponseDto createCategory2(
            CategoryRequest requestDto) {

        String imagePath = null;

        if (requestDto.getBannerImage() != null && !requestDto.getBannerImage().isEmpty()) {
            imagePath = storageService.store(requestDto.getBannerImage());
        }

        Category category = new Category();
        category.setCategoryName(requestDto.getCategoryName());
        category.setDescription(requestDto.getDescription());
        category.setImageUrl(imagePath);

        Category savedCategory = categoryRepository.save(category);

        return mapToResponseDto(savedCategory);
    }


    // METHOD 3 : RequestPart based
    @Override
    public CategoryResponseDto createCategory3(
            CategoryRequestDto requestDto,
            MultipartFile bannerImage) {

        String imagePath = storageService.store(bannerImage);

        Category category = new Category();
        category.setCategoryName(requestDto.getCategoryName());
        category.setDescription(requestDto.getDescription());
        category.setImageUrl(imagePath);

        Category savedCategory = categoryRepository.save(category);

        return mapToResponseDto(savedCategory);
    }


    // COMMON MAPPER METHOD
    private CategoryResponseDto mapToResponseDto(Category category) {

        CategoryResponseDto responseDto = new CategoryResponseDto();
        responseDto.setId(category.getPkCategoryId());
        responseDto.setCategoryName(category.getCategoryName());
        responseDto.setDescription(category.getDescription());
        responseDto.setImageUrl(category.getImageUrl());

        return responseDto;
    }
}