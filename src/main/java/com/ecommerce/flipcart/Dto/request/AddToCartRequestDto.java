package com.ecommerce.flipcart.Dto.request;

import lombok.Data;

@Data
public class AddToCartRequestDto {
    private Long productId;
    private int quantity;
}
