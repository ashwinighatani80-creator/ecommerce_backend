package com.ecommerce.flipcart.Dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDto {

    private Long id;
    private String name;
    private String description;
    private Integer stock;
    private Double price;
    private Long fkCategoryId;
    private Long fkSellerId;

}
