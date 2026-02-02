package com.ecommerce.flipcart.Dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class CategoryRequest {
    @NotBlank(message = "Category name is required")
    private String categoryName;
    private String description;
    private MultipartFile bannerImage;
}
