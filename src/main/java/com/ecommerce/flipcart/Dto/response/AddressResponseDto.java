package com.ecommerce.flipcart.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressResponseDto {
    private Long id;

    // Person details
    private String fullName;
    private String phoneNumber;
    private String alternatePhone;

    // Address details
    private String addressLine1;


    private String city;
    private String state;
    private String country;
    private String postalCode;

    // Address type
    private String addressType;
    private Boolean isDefault;

    // Metadata
    private Boolean isActive;
}
