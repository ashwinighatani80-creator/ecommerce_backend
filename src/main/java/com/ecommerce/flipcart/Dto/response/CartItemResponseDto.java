package com.ecommerce.flipcart.Dto.response;

import lombok.Data;

@Data
public class CartItemResponseDto {
    private Long cartItemId;
    private Long productId;
    private String productName;
    private double price;
    private int quantity;
    private double totalPrice;
}
