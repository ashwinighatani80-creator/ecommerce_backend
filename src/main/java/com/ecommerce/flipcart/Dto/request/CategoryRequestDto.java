package com.ecommerce.flipcart.Dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class CategoryRequestDto {
        @NotBlank(message = "Category name is required")
        private String categoryName;
        private String imageUrl;
        private String description;

    }

