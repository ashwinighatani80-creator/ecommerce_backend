package com.ecommerce.flipcart.service;

import com.ecommerce.flipcart.Dto.request.AddressRequestDto;
import com.ecommerce.flipcart.Dto.response.AddressResponseDto;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface AddressService {
 AddressResponseDto createAddress(AddressRequestDto addressRequestDto);
 List<AddressResponseDto>getAddress();
 AddressResponseDto updateAddress(Long id,AddressRequestDto addressRequestDto);
 Void deleteAddress(Long id);

}
