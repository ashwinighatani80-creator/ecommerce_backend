package com.ecommerce.flipcart.service.Impl;

import com.ecommerce.flipcart.Dto.request.ProductRequestDto;
import com.ecommerce.flipcart.Dto.response.ProductImageResponseDto;
import com.ecommerce.flipcart.Dto.response.ProductResponseDto;
import com.ecommerce.flipcart.entity.Category;
import com.ecommerce.flipcart.entity.Product;
import com.ecommerce.flipcart.entity.ProductImage;
import com.ecommerce.flipcart.entity.Seller;
import com.ecommerce.flipcart.exception.ResourceNotFoundException;
import com.ecommerce.flipcart.repository.CategoryRepository;
import com.ecommerce.flipcart.repository.ProductRepository;
import com.ecommerce.flipcart.repository.SellerRepository;
import com.ecommerce.flipcart.service.ProductService;
import com.ecommerce.flipcart.storage.StorageService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private SellerRepository sellerRepository;
    @Autowired
    private StorageService storageService;


    @Override
    @Transactional
    public ProductResponseDto addProduct1(ProductRequestDto productRequestDto, List<MultipartFile> images) {
        Category category = categoryRepository.findById(productRequestDto.getFkCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Seller seller = sellerRepository.findById(productRequestDto.getFkSellerId())
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found"));

//        if (!Boolean.TRUE.equals(seller.getVerified())) {
//            throw new BadRequestException("Seller is not verified");
//        }
//
        // DTO->Entity
        Product product = new Product();
        product.setName(productRequestDto.getName());
        product.setDescription(productRequestDto.getDescription());
        product.setPrice(productRequestDto.getPrice());
        product.setStock(productRequestDto.getStock());
        //category
        product.setCategory(category);
        //seller
        product.setSeller(seller);

        // ✅ ADD PRODUCT IMAGES
        if (images != null && !images.isEmpty()) {

            int index = 0;
            for (MultipartFile file : images) {

                ProductImage image = new ProductImage();
                image.setImgUrl(storageService.store(file));
                image.setFileName(file.getOriginalFilename());
                image.setPrimary(index == 0); // first image primary
                image.setProduct(product);
                product.getImages().add(image);
                index++;
            }
        }


        //saved product in table
        Product savedProduct = productRepository.save(product);

        ProductResponseDto response = new ProductResponseDto();
        response.setPrice(savedProduct.getPrice());
        response.setStock(savedProduct.getStock());
        response.setDescription(savedProduct.getDescription());
        response.setName(savedProduct.getName());
        //category info
        response.setCategoryId(savedProduct.getCategory().getPkCategoryId());
        response.setCategoryName(savedProduct.getCategory().getCategoryName());
        response.setSellerId(savedProduct.getSeller().getPkSellerId());
        response.setSellerStoreName(savedProduct.getSeller().getStoreName());
//        List<ProductImageResponseDto> imageResponses =
//                savedProduct.getImages()
//                        .stream()
//                        .map(image -> {
//                            ProductImageResponseDto dto = new ProductImageResponseDto();
//                            dto.setPkProductImageId(image.getPkProductImageId());
//                            dto.setUrl(image.getImgUrl());
//                            dto.setImageName(image.getFileName());
//                            dto.setIsPrimary(image.isPrimary());
//                            return dto;
//                        })
//                        .toList(); // Java 16+
//
//        response.setImages(imageResponses);
        response.setImages(savedProduct.getImages()
                .stream()
                .map(image -> {
                    ProductImageResponseDto dto = new ProductImageResponseDto();
                    dto.setPkProductImageId(image.getPkProductImageId());
                    dto.setUrl(image.getImgUrl());
                    dto.setImageName(image.getFileName());
                    dto.setIsPrimary(image.isPrimary());
                    return dto;
                })
                .toList()); // Java 16+);
        return response;
    }
    @Override
    public List<ProductResponseDto> findAllProduct() {
        List<Product> productList = productRepository.findAll();
        List<ProductResponseDto> products = new ArrayList<>();

        for (Product product : productList) {
            ProductResponseDto productResponseDto = new ProductResponseDto();
            productResponseDto.setId(product.getPkProductId());
            productResponseDto.setName(product.getName());
            productResponseDto.setDescription(product.getDescription());
            productResponseDto.setPrice(product.getPrice());
            productResponseDto.setStock(product.getStock());
            products.add(productResponseDto);

        }
        return products;
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto) {

        // 1️⃣ Find existing product or throw 404
        Product existing = productRepository.findById(id).orElseThrow(() ->
                        new ResourceNotFoundException("Product not found with id " + id));

        // 2️⃣ Update only provided (non-null) fields
        if (productRequestDto.getName() != null) {
            existing.setName(productRequestDto.getName());
        }

        if (productRequestDto.getDescription() != null) {
            existing.setDescription(productRequestDto.getDescription());
        }

        if (productRequestDto.getStock() != null) {
            existing.setPrice(productRequestDto.getPrice());
        }

        if (productRequestDto.getStock() != null) {
            existing.setStock(productRequestDto.getStock());
        }

        // 3️⃣ Save updated product
        Product updatedProduct = productRepository.save(existing);

        // 4️⃣ Convert Entity → Response DTO
        ProductResponseDto responseDto = new ProductResponseDto();
        responseDto.setId(updatedProduct.getPkProductId());
        responseDto.setName(updatedProduct.getName());
        responseDto.setDescription(updatedProduct.getDescription());
        responseDto.setPrice(updatedProduct.getPrice());
        responseDto.setStock(updatedProduct.getStock());

        return responseDto;
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
            // Delete product
           productRepository.delete(product);
    }



}
