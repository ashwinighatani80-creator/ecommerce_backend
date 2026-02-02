package com.ecommerce.flipcart.service.Impl;

import com.ecommerce.flipcart.Dto.request.SellerRequestDto;
import com.ecommerce.flipcart.Dto.response.SellerResponseDto;
import com.ecommerce.flipcart.entity.Seller;
import com.ecommerce.flipcart.entity.User;
import com.ecommerce.flipcart.exception.ResourceNotFoundException;
import com.ecommerce.flipcart.repository.SellerRepository;
import com.ecommerce.flipcart.repository.UserRepository;
import com.ecommerce.flipcart.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class SellerServiceImpl implements SellerService {
@Autowired
    private SellerRepository sellerRepository;
@Autowired
    private  UserRepository userRepository;

    @Override
    public SellerResponseDto createSeller(SellerRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (sellerRepository.existsByUserPkUserId(user.getPkUserId())) {
            throw new RuntimeException("Seller already exists for this user");
        }

        Seller seller = new Seller();
        seller.setStoreName(dto.getStoreName());
        seller.setVerified(false);
        seller.setUser(user);

        return mapToResponse(sellerRepository.save(seller));
    }

    @Override
    public SellerResponseDto getSellerById(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        return mapToResponse(seller);
    }

    @Override
    public List<SellerResponseDto> getAllSellers() {
        return sellerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SellerResponseDto verifySeller(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        seller.setVerified(true);
        return mapToResponse(sellerRepository.save(seller));
    }

    @Override
    public void deleteSeller(Long sellerId) {
        sellerRepository.deleteById(sellerId);
    }


    private SellerResponseDto mapToResponse(Seller seller) {
        SellerResponseDto dto = new SellerResponseDto();
        dto.setSellerId(seller.getPkSellerId());
        dto.setStoreName(seller.getStoreName());
        dto.setVerified(seller.getVerified());
        dto.setUserId(seller.getUser().getPkUserId());
        dto.setUserName(seller.getUser().getName());
        dto.setUserEmail(seller.getUser().getEmail());
        return dto;
    }
}
