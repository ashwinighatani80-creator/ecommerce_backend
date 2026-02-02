package com.ecommerce.flipcart.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartResponseDto {
    private Long cartId;
    private Long userId;
    private String userName;
    private List<CartItemResponseDto> items;
    private double cartTotal;
}
