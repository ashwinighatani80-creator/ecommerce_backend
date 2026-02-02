package com.ecommerce.flipcart.Dto.request;

import com.ecommerce.flipcart.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {

    private Long id;
    private String name;
    @NotBlank(message = "Email is Require")
    @Email(message = "Provide inValid format of Email")
    private String email;


    @NotBlank(message = "Password is Require")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$",
            message = "Password must contain uppercase, lowercase, number, special character and min 8 chars"
    )
    private String password;
    private Boolean isActive;

    private Role role;
    @NotBlank(message = "Phone Number Is Required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Phone Number")
    private String phoneNumber;


}
