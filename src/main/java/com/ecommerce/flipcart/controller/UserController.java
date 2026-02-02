package com.ecommerce.flipcart.controller;

import com.ecommerce.flipcart.Dto.ResponseDto;
import com.ecommerce.flipcart.Dto.request.LoginRequestDto;
import com.ecommerce.flipcart.Dto.request.UserRequestDto;
import com.ecommerce.flipcart.Dto.response.UserResponseDto;
import com.ecommerce.flipcart.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDto<UserResponseDto>> registerUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto savedUser = userService.register(userRequestDto);
        ResponseDto<UserResponseDto> response = new ResponseDto<>();
        response.setData(savedUser);
        response.setMessage("User Registered Successfully");
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setSuccess(true);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @PostMapping("/login")
    public ResponseEntity<ResponseDto<UserResponseDto>> loginUser(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        UserResponseDto authenticatedUser = userService.login(loginRequestDto);
        ResponseDto<UserResponseDto> response = new ResponseDto<>();
        response.setData(authenticatedUser);
        response.setMessage("user login Successful");
        response.setStatusCode(HttpStatus.OK.value());
        response.setSuccess(true);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseDto<List<UserResponseDto>>> getAllUser()
    {
      List<UserResponseDto> allUser= userService.findAllUser();
        ResponseDto<List<UserResponseDto>> response = new ResponseDto<>();
        response.setData(allUser);
        response.setMessage("All User Fetched Successfully ");
        response.setStatusCode(HttpStatus.OK.value());
        response.setSuccess(true);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/all/get")
    public ResponseEntity<List<UserResponseDto>> getAllUsers()
    {
        List<UserResponseDto> allUser= userService.findAllUser();
        return new ResponseEntity<>(allUser,HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDto<UserResponseDto>> updateUser(@PathVariable Long id,
            @RequestBody UserRequestDto userRequestDto) {

        UserResponseDto updatedUser = userService.updateUSers(id, userRequestDto);
        ResponseDto<UserResponseDto> response = new ResponseDto<>();
        response.setSuccess(true);
        response.setData(updatedUser);
        response.setMessage("User updated successfully");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDto<Void>>deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        ResponseDto<Void> deleted = new ResponseDto<>();
        deleted.setMessage("User Deleted Successfully");
        deleted.setStatusCode(HttpStatus.NO_CONTENT.value());
        deleted.setSuccess(true);
        return ResponseEntity.status(HttpStatus.OK).body(deleted);
    }


}




