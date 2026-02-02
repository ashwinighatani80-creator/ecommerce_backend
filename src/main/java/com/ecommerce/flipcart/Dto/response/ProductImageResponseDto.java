package com.ecommerce.flipcart.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductImageResponseDto {
    private Long pkProductImageId;
    private String imageName;
    private String  url;
    private Boolean isPrimary;


}
