package com.ecommerce.flipcart.controller;

import com.ecommerce.flipcart.Dto.ResponseDto;
import com.ecommerce.flipcart.Dto.request.CategoryRequest;
import com.ecommerce.flipcart.Dto.request.CategoryRequestDto;
import com.ecommerce.flipcart.Dto.response.CategoryResponseDto;
import com.ecommerce.flipcart.entity.Category;
import com.ecommerce.flipcart.service.CategoryService;

import com.ecommerce.flipcart.storage.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private StorageService storageService;

    @PostMapping("/add")
    public ResponseEntity<ResponseDto<CategoryResponseDto>> addCategory(@RequestBody CategoryRequestDto categoryRequestDto) {

        CategoryResponseDto savedCategory = categoryService.createCategory(categoryRequestDto);

        ResponseDto<CategoryResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Category added successfully");
        response.setData(savedCategory);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/add1")
    public ResponseEntity<ResponseDto<CategoryResponseDto>> addCategory1(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("bannerImage") MultipartFile bannerImage) {

        CategoryResponseDto savedCategory =
                categoryService.createCategory1(name, description, bannerImage);

        ResponseDto<CategoryResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Category added successfully");
        response.setData(savedCategory);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/add2")
    public ResponseEntity<ResponseDto<CategoryResponseDto>> addCategory2(
            @ModelAttribute CategoryRequest requestDto) {

        CategoryResponseDto savedCategory =
                categoryService.createCategory2(requestDto);

        ResponseDto<CategoryResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Category added successfully");
        response.setData(savedCategory);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping(value = "/add3", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseDto<CategoryResponseDto>> addCategory3(
            @RequestPart("requestDto") CategoryRequestDto requestDto,
            @RequestPart("bannerImage") MultipartFile bannerImage) {

        CategoryResponseDto savedCategory =
                categoryService.createCategory3(requestDto, bannerImage);

        ResponseDto<CategoryResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Category added successfully");
        response.setData(savedCategory);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<ResponseDto<List<CategoryResponseDto>>> getAllCategory() {

        List<CategoryResponseDto> categories = categoryService.getAllCategories();

        ResponseDto<List<CategoryResponseDto>> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Categories fetched successfully");
        response.setData(categories);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDto<CategoryResponseDto>> updateCategory(@PathVariable Long id,@RequestBody CategoryRequestDto categoryRequestDto) {

        CategoryResponseDto updatedCategory = categoryService.updateCategory(id, categoryRequestDto);
        ResponseDto<CategoryResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Category updated successfully");
        response.setData(updatedCategory);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDto<String>> deleteCategory(
            @PathVariable Long id) {

        categoryService.deleteCategory(id);
        ResponseDto<String> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Category deleted successfully");
        response.setData("Deleted");

        return ResponseEntity.ok(response);
    }
}
