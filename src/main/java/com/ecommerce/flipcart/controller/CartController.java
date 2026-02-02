package com.ecommerce.flipcart.controller;

import com.ecommerce.flipcart.Dto.ResponseDto;
import com.ecommerce.flipcart.Dto.request.AddToCartRequestDto;
import com.ecommerce.flipcart.Dto.request.CartRequestDto;
import com.ecommerce.flipcart.Dto.response.CartResponseDto;
import com.ecommerce.flipcart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    CartService cartService;

    @PostMapping("/add-to-cart")
    public ResponseEntity<ResponseDto<CartResponseDto>> addToCart(
            @RequestParam Long userId,
            @RequestBody AddToCartRequestDto request) {

        CartResponseDto cart = cartService.addToCart(userId, request);

        return ResponseEntity.ok(
                ResponseDto.success("Item added to cart", cart)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ResponseDto<CartResponseDto>> getCart(
            @PathVariable Long userId) {

        CartResponseDto cart = cartService.getCartByUser(userId);

        return ResponseEntity.ok(
                ResponseDto.success("Cart fetched", cart)
        );
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto<CartResponseDto>> updateQuantity(
            @RequestParam Long cartItemId,
            @RequestParam int quantity) {

        CartResponseDto cart =
                cartService.updateQuantity(cartItemId, quantity);

        return ResponseEntity.ok(
                ResponseDto.success("Quantity updated", cart)
        );
    }

    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<ResponseDto<Void>> removeItem(
            @PathVariable Long cartItemId) {

        cartService.removeItem(cartItemId);

        return ResponseEntity.ok(
                ResponseDto.success("Item removed", null)
        );
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<ResponseDto<Void>> clearCart(
            @PathVariable Long userId) {

        cartService.clearCart(userId);

        return ResponseEntity.ok(
                ResponseDto.success("Cart cleared", null)
        );
    }

}
