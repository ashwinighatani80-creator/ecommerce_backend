package com.ecommerce.flipcart.controller;

import org.springframework.web.bind.annotation.RestController;
import com.ecommerce.flipcart.Dto.ResponseDto;
import com.ecommerce.flipcart.Dto.request.SellerRequestDto;
import com.ecommerce.flipcart.Dto.response.SellerResponseDto;
import com.ecommerce.flipcart.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sellers")
@RequiredArgsConstructor
public class SellerController {

    private final SellerService sellerService;

    // CREATE SELLER
    @PostMapping
    public ResponseEntity<ResponseDto<SellerResponseDto>> createSeller(
            @RequestBody SellerRequestDto dto) {

        return new ResponseEntity<>(
                new ResponseDto<>("Seller created",true, sellerService.createSeller(dto),HttpStatus.CREATED.value()),
                HttpStatus.CREATED
        );
    }

    // GET SELLER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto<SellerResponseDto>> getSellerById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ResponseDto<>("Seller fetched",true, sellerService.getSellerById(id),HttpStatus.OK.value())
        );
    }

    // GET ALL SELLERS
    @GetMapping
    public ResponseEntity<ResponseDto<List<SellerResponseDto>>> getAllSellers() {

        return ResponseEntity.ok(
                new ResponseDto<>("All sellers fetched",true, sellerService.getAllSellers(),HttpStatus.OK.value())
        );
    }

    // VERIFY SELLER
    @PutMapping("/{id}/verify")
    public ResponseEntity<ResponseDto<SellerResponseDto>> verifySeller(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ResponseDto<>("Seller verified", sellerService.verifySeller(id))
        );
    }

    // DELETE SELLER
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto<Void>> deleteSeller(
            @PathVariable Long id) {

        sellerService.deleteSeller(id);
        return ResponseEntity.ok(
                new ResponseDto<>("Seller deleted", null)
        );
    }
}
