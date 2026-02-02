package com.ecommerce.flipcart.service;

import com.ecommerce.flipcart.Dto.request.AddToCartRequestDto;
import com.ecommerce.flipcart.Dto.request.CartRequestDto;
import com.ecommerce.flipcart.Dto.response.CartResponseDto;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface CartService {


    CartResponseDto addToCart(Long userId, AddToCartRequestDto request);

    CartResponseDto getCartByUser(Long userId);

    CartResponseDto updateQuantity(Long cartItemId, int quantity);

    void removeItem(Long cartItemId);

    void clearCart(Long userId);
}
