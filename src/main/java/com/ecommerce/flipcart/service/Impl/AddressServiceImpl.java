package com.ecommerce.flipcart.service.Impl;

import com.ecommerce.flipcart.Dto.request.AddressRequestDto;
import com.ecommerce.flipcart.Dto.response.AddressResponseDto;
import com.ecommerce.flipcart.entity.Address;
import com.ecommerce.flipcart.entity.User;
import com.ecommerce.flipcart.exception.ResourceNotFoundException;
import com.ecommerce.flipcart.repository.AddressRepository;
import com.ecommerce.flipcart.repository.UserRepository;
import com.ecommerce.flipcart.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class AddressServiceImpl implements AddressService {
   @Autowired
    AddressRepository addressRepository;
   @Autowired
    UserRepository userRepository;
    @Override
    public AddressResponseDto createAddress(AddressRequestDto addressRequestDto) {
        User user = userRepository.findById(addressRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Address address=new Address();
        address.setFullName(addressRequestDto.getFullName());
        address.setAddressLine1(addressRequestDto.getAddressLine1());
        address.setAddressType(addressRequestDto.getAddressType());
        address.setCity(addressRequestDto.getCity());
        address.setFullName(addressRequestDto.getFullName());
        address.setAlternatePhone(addressRequestDto.getAlternatePhone());
        address.setIsDefault(addressRequestDto.getIsDefault());
        address.setCountry(addressRequestDto.getCountry());
        address.setAddressType(addressRequestDto.getAddressType());
        address.setPostalCode(addressRequestDto.getPostalCode());
        address.setState(addressRequestDto.getState());
        address.setPhoneNumber(addressRequestDto.getPhoneNumber());
        address.setUser(user);
           Address savedAddress= addressRepository.save(address);

           AddressResponseDto response=new AddressResponseDto();
           response.setAddressType(savedAddress.getAddressType());
           response.setAddressLine1(savedAddress.getAddressLine1());
           response.setCity(savedAddress.getCity());
           response.setState(savedAddress.getState());
           response.setAlternatePhone(savedAddress.getAlternatePhone());
           response.setFullName(savedAddress.getFullName());
           response.setPostalCode(savedAddress.getPostalCode());
           response.setAddressType(savedAddress.getAddressType());
           response.setAddressLine1(savedAddress.getAddressLine1());
           response.setPhoneNumber(savedAddress.getPhoneNumber());
           response.setAlternatePhone(savedAddress.getAlternatePhone());
           response.setCountry(savedAddress.getCountry());
           response.setIsDefault(savedAddress.getIsDefault());
           return response;

    }

    @Override
    public List<AddressResponseDto> getAddress() {
        List<Address> addressList =addressRepository.findAll();
        List<AddressResponseDto>responseList=new ArrayList<>();
        for(Address address: addressList)
        {
            AddressResponseDto response=new AddressResponseDto();
            response.setCity(address.getCity());
           response.setAddressLine1(address.getAddressLine1());
            response.setAddressType(address.getAddressType());
            response.setId(address.getPkAddressId());
            response.setState(address.getState());
            response.setPostalCode(address.getPostalCode());
            response.setCountry(address.getCountry());
            response.setIsDefault(address.getIsDefault());
            response.setPhoneNumber(address.getPhoneNumber());
            response.setCity(address.getCity());
            response.setFullName(address.getFullName());
            response.setAlternatePhone(address.getAlternatePhone());
            response.setIsActive(address.getIsActive());
            responseList.add(response);
        }
        return responseList;
    }

    @Override
    public AddressResponseDto updateAddress(Long id, AddressRequestDto dto) {

        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: " + id));

        address.setFullName(dto.getFullName());
        address.setAddressLine1(dto.getAddressLine1());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setCountry(dto.getCountry());
        address.setPostalCode(dto.getPostalCode());
        address.setPhoneNumber(dto.getPhoneNumber());
        address.setAlternatePhone(dto.getAlternatePhone());
        address.setIsDefault(dto.getIsDefault());
        address.setAddressType(dto.getAddressType());

        Address updated = addressRepository.save(address);

        AddressResponseDto response = new AddressResponseDto();
        response.setId(updated.getPkAddressId());
        response.setFullName(updated.getFullName());
        response.setAddressLine1(updated.getAddressLine1());
        response.setCity(updated.getCity());
        response.setState(updated.getState());
        response.setCountry(updated.getCountry());
        response.setPostalCode(updated.getPostalCode());
        response.setPhoneNumber(updated.getPhoneNumber());
        response.setAlternatePhone(updated.getAlternatePhone());
        response.setIsDefault(updated.getIsDefault());
        response.setAddressType(updated.getAddressType());
        response.setIsActive(updated.getIsActive());

        return response;
    }


    @Override
    public Void deleteAddress(Long id) {

        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: " + id));

        addressRepository.delete(address);
        return null;
    }

}
