package com.ecommerce.flipcart.Dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequestDto {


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
        private String addressType;   // HOME / OFFICE
        private Boolean isDefault;

        private Long userId;
}


