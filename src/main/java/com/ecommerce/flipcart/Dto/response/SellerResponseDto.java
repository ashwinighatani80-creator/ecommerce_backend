package com.ecommerce.flipcart.Dto.response;

import lombok.Data;

@Data
public class SellerResponseDto {
    private Long sellerId;
    private String storeName;
    private Boolean verified;

    private Long userId;
    private String userName;
    private String userEmail;
}
