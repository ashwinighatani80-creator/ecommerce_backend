package com.ecommerce.flipcart.controller;

import com.ecommerce.flipcart.Dto.ResponseDto;
import com.ecommerce.flipcart.Dto.request.AddressRequestDto;
import com.ecommerce.flipcart.Dto.response.AddressResponseDto;
import com.ecommerce.flipcart.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired
    AddressService addressService;

    @PostMapping("/add")
    public ResponseEntity<ResponseDto<AddressResponseDto>> addAddress(@RequestBody AddressRequestDto addressRequestDto) {
        AddressResponseDto savedAddress = addressService.createAddress(addressRequestDto);
        ResponseDto<AddressResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Category added successfully");
        response.setData(savedAddress);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<ResponseDto<List<AddressResponseDto>>> getAddress() {
        List<AddressResponseDto> address = addressService.getAddress();
        ResponseDto<List<AddressResponseDto>> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Category added successfully");
        response.setData(address);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDto<AddressResponseDto>> updateAddress(@PathVariable Long id, @RequestBody AddressRequestDto addressRequestDto) {
        AddressResponseDto update = addressService.updateAddress(id, addressRequestDto);
        ResponseDto<AddressResponseDto> response = new ResponseDto<>();
        response.setData(update);
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Address Updated Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDto<String>> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        ResponseDto<String> deleted = new ResponseDto<>();
        deleted.setMessage("Address Deleted Successfully");
        deleted.setSuccess(true);
        deleted.setStatusCode(HttpStatus.OK.value());
        deleted.setData("Deleted");
        return new ResponseEntity<>(deleted, HttpStatus.OK);
    }
}
