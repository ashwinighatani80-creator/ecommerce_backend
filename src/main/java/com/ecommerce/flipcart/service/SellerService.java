package com.ecommerce.flipcart.service;

import com.ecommerce.flipcart.Dto.request.SellerRequestDto;
import com.ecommerce.flipcart.Dto.response.SellerResponseDto;

import java.util.List;

public interface SellerService {

    SellerResponseDto createSeller(SellerRequestDto dto);

    SellerResponseDto getSellerById(Long sellerId);

    List<SellerResponseDto> getAllSellers();

    SellerResponseDto verifySeller(Long sellerId);

    void deleteSeller(Long sellerId);
}
