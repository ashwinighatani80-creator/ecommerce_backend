package com.ecommerce.flipcart.Dto.response;

import com.ecommerce.flipcart.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private Boolean isActive;
    private Role role;
    private String phoneNumber;
}
