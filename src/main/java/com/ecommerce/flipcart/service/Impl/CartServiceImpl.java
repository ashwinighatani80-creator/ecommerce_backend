package com.ecommerce.flipcart.service.Impl;
import com.ecommerce.flipcart.Dto.request.AddToCartRequestDto;
import com.ecommerce.flipcart.Dto.response.CartItemResponseDto;
import com.ecommerce.flipcart.Dto.response.CartResponseDto;
import com.ecommerce.flipcart.entity.Cart;
import com.ecommerce.flipcart.entity.CartItem;
import com.ecommerce.flipcart.entity.Product;
import com.ecommerce.flipcart.entity.User;
import com.ecommerce.flipcart.exception.BadRequestException;
import com.ecommerce.flipcart.exception.ResourceNotFoundException;
import com.ecommerce.flipcart.repository.CartItemRepository;
import com.ecommerce.flipcart.repository.CartRepository;
import com.ecommerce.flipcart.repository.ProductRepository;
import com.ecommerce.flipcart.repository.UserRepository;
import com.ecommerce.flipcart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public CartResponseDto addToCart(Long userId, AddToCartRequestDto request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getStock() < request.getQuantity()) {
            throw new BadRequestException("Insufficient stock");
        }

        Cart cart = cartRepository.findByUser(user).orElseGet(
                () -> cartRepository.save(new Cart(null, user, new ArrayList<>())));

        Optional<CartItem> existingItem = cart.getCartItems().stream()
                        .filter(i -> i.getProduct().getPkProductId().equals(product.getPkProductId()))
                        .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(request.getQuantity());
            cart.getCartItems().add(item);
        }

        cartRepository.save(cart);

        return mapToCartResponse(cart);
    }

    // =========================
    // GET CART BY USER
    // =========================
    @Override
    public CartResponseDto getCartByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        return mapToCartResponse(cart);
    }

    // =========================
    // UPDATE ITEM QUANTITY
    // =========================
    @Override
    public CartResponseDto updateQuantity(Long cartItemId, int quantity) {

        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        Product product = cartItem.getProduct();

        if (product.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);

        return mapToCartResponse(cartItem.getCart());
    }

    // =========================
    // REMOVE ITEM FROM CART
    // =========================
    @Override
    public void removeItem(Long cartItemId) {

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        cartItemRepository.delete(cartItem);
    }

    // =========================
    // CLEAR CART
    // =========================
    @Override
    public void clearCart(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getCartItems().clear();
        cartRepository.save(cart);
    }

    // =========================
    // MAPPER METHOD
    // =========================
    private CartResponseDto mapToCartResponse(Cart cart) {

        List<CartItemResponseDto> items = cart.getCartItems().stream().map(item -> {

            CartItemResponseDto dto = new CartItemResponseDto();
            dto.setCartItemId(item.getPkCartItemId());
            dto.setProductId(item.getProduct().getPkProductId());
            dto.setProductName(item.getProduct().getName());
            dto.setPrice(item.getProduct().getPrice());
            dto.setQuantity(item.getQuantity());
            dto.setTotalPrice(item.getProduct().getPrice() * item.getQuantity());

            return dto;
        }).toList();

        double cartTotal = items.stream()
                .mapToDouble(CartItemResponseDto::getTotalPrice)
                .sum();

        CartResponseDto response = new CartResponseDto();
        response.setCartId(cart.getPkCartId());
        response.setUserId(cart.getUser().getPkUserId());
        response.setItems(items);
        response.setCartTotal(cartTotal);

        return response;
    }



}
