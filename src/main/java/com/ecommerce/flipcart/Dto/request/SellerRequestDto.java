package com.ecommerce.flipcart.Dto.request;

import lombok.Data;

@Data
public class SellerRequestDto {
    private String storeName;
    private Long userId;   // FK reference
}



