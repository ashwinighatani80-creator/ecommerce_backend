package com.ecommerce.flipcart.service.Impl;

import com.ecommerce.flipcart.Dto.request.LoginRequestDto;
import com.ecommerce.flipcart.Dto.request.UserRequestDto;
import com.ecommerce.flipcart.Dto.response.UserResponseDto;
import com.ecommerce.flipcart.entity.User;
import com.ecommerce.flipcart.exception.BadRequestException;
import com.ecommerce.flipcart.exception.DuplicateEmailException;
import com.ecommerce.flipcart.exception.ResourceNotFoundException;
import com.ecommerce.flipcart.repository.UserRepository;
import com.ecommerce.flipcart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserResponseDto register(UserRequestDto userRequestDto) {

        if (userRepository.existsByEmail(userRequestDto.getEmail())) {
            throw new DuplicateEmailException("Email Already Exists");
        }

        // 1️⃣ DTO → Entity
        User user = new User();
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setRole(userRequestDto.getRole());
        user.setPassword(userRequestDto.getPassword()); // later we encrypt
        user.setIsActive(true);
        user.setPhoneNumber(userRequestDto.getPhoneNumber());

        // 2️⃣ Save entity
        User savedUser = userRepository.save(user);

        // 3️⃣ Entity → DTO (response)
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(savedUser.getPkUserId());
        responseDto.setName(savedUser.getName());
        responseDto.setEmail(savedUser.getEmail());
        responseDto.setRole(savedUser.getRole());
        responseDto.setIsActive(savedUser.getIsActive());
        responseDto.setPhoneNumber(savedUser.getPhoneNumber());
        return responseDto;


    }

    @Override
    public List<UserResponseDto> findAllUser() {
        List<User> userList = userRepository.findAll();
        List<UserResponseDto> newList = new ArrayList<>();
        for (User user : userList) {
            // 3️⃣ Entity → DTO (response)
            UserResponseDto responseDto = new UserResponseDto();
            responseDto.setId(user.getPkUserId());
            responseDto.setName(user.getName());
            responseDto.setEmail(user.getEmail());
            responseDto.setRole(user.getRole());
            responseDto.setIsActive(user.getIsActive());
            responseDto.setPhoneNumber(user.getPhoneNumber());
            newList.add(responseDto);
        }
        return newList;
    }

    @Override
    public UserResponseDto updateUSers(Long id, UserRequestDto userRequestDto) {

        // 1️⃣ Fetch the existing user from database using the given ID.
        // If user is not found, throw an exception.
        User existing = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id));

        // 2️⃣ Update ONLY the fields that are present in the request payload.
        // This ensures partial update behavior and avoids overwriting existing data with null.
        if (userRequestDto.getName() != null) {
            existing.setName(userRequestDto.getName());
        }

        if (userRequestDto.getEmail() != null) {
            existing.setEmail(userRequestDto.getEmail());
        }

        if (userRequestDto.getRole() != null) {
            existing.setRole(userRequestDto.getRole());
        }

        if (userRequestDto.getPassword() != null) {
            // Password will be encrypted later before saving
            existing.setPassword(userRequestDto.getPassword());
        }

        if (userRequestDto.getPhoneNumber() != null) {
            existing.setPhoneNumber(userRequestDto.getPhoneNumber());
        }

        // 3️⃣ Persist/save the updated entity back to the database.
        // Since the ID already exists, JPA will perform an UPDATE operation.
        User updated = userRepository.save(existing);

        // 4️⃣ Map the updated entity data to response DTO.
        // Sensitive fields like password are NOT exposed in the response.
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(updated.getPkUserId());
        responseDto.setName(updated.getName());
        responseDto.setEmail(updated.getEmail());
        responseDto.setRole(updated.getRole());
        responseDto.setIsActive(updated.getIsActive());
        responseDto.setPhoneNumber(updated.getPhoneNumber());

        // 5️⃣ Return the response DTO to the controller.
        return responseDto;
    }



    @Override
    public void deleteUser(Long id) {
        // 1️⃣ Fetch the existing user from database using the given ID.
        // If user is not found, throw an exception.
        User existing = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id));
        if (existing!=null){
            userRepository.deleteById(id);
        }
    }

    @Override
    public UserResponseDto login(LoginRequestDto loginRequestDto) {
        User existing= userRepository.findByEmailAndPassword(loginRequestDto.getEmail(),loginRequestDto.getPassword());
       if(existing==null){
           throw  new ResourceNotFoundException("invalid username or password");
       }
        UserResponseDto response= new UserResponseDto();
        response.setName(existing.getName());
        response.setId(existing.getPkUserId());
        response.setEmail(existing.getEmail());
        response.setIsActive(existing.getIsActive());
        response.setPhoneNumber(existing.getPhoneNumber());
        response.setRole(existing.getRole());
        return response;
    }


}
