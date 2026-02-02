package com.ecommerce.flipcart.Dto.response;

import com.ecommerce.flipcart.entity.ProductImage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    //extra
    private Long categoryId;
    private String categoryName;

    private Long sellerId;
    private String sellerStoreName;
    List<ProductImageResponseDto> images=new ArrayList<>();

}
