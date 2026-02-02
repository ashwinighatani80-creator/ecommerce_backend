package com.ecommerce.flipcart.controller;

import com.ecommerce.flipcart.Dto.ResponseDto;
import com.ecommerce.flipcart.Dto.request.ProductRequestDto;

import com.ecommerce.flipcart.Dto.response.ProductResponseDto;

import com.ecommerce.flipcart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;


    @PostMapping(path = "/add",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseDto<ProductResponseDto>> addProduct1(
            @RequestPart ProductRequestDto productRequestDto,
            @RequestPart List<MultipartFile> images) {

        ProductResponseDto savedProduct = productService.addProduct1(productRequestDto,images);

        ResponseDto<ProductResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Product added successfully");
        response.setData(savedProduct);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // ✅ GET ALL PRODUCTS
    @GetMapping("/getAll")
    public ResponseEntity<ResponseDto<List<ProductResponseDto>>> getAllProduct() {

        List<ProductResponseDto> products =
                productService.findAllProduct();

        ResponseDto<List<ProductResponseDto>> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Products fetched successfully");
        response.setData(products);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ✅ UPDATE PRODUCT
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDto<ProductResponseDto>> updateProduct(@PathVariable Long id,
            @RequestBody ProductRequestDto productRequestDto) {

        ProductResponseDto updatedProduct = productService.updateProduct(id, productRequestDto);

        ResponseDto<ProductResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Product updated successfully");
        response.setData(updatedProduct);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ✅ DELETE PRODUCT
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDto<String>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        ResponseDto<String> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Product deleted successfully");
        response.setData("Deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
