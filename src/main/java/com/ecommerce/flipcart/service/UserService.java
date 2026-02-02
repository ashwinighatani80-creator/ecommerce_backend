package com.ecommerce.flipcart.service;

import com.ecommerce.flipcart.Dto.request.LoginRequestDto;
import com.ecommerce.flipcart.Dto.request.UserRequestDto;
import com.ecommerce.flipcart.Dto.response.UserResponseDto;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {
    UserResponseDto register(UserRequestDto userRequestDto);


    List<UserResponseDto> findAllUser();
    UserResponseDto updateUSers(Long id, UserRequestDto userRequestDto);
    void deleteUser(Long id);

    UserResponseDto login(@Valid LoginRequestDto loginRequestDto);
}
