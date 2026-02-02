package com.ecommerce.flipcart.service;

import com.ecommerce.flipcart.Dto.request.ProductRequestDto;
import com.ecommerce.flipcart.Dto.response.ProductResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductService {

    List<ProductResponseDto> findAllProduct();

    ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto);

    void deleteProduct(Long id);

    ProductResponseDto addProduct1(ProductRequestDto productRequestDto, List<MultipartFile> images);
}
