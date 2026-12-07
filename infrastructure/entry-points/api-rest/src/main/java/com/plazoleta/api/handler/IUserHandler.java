package com.plazoleta.api.handler;

import com.plazoleta.api.dto.request.UserRequestDto;
import com.plazoleta.api.dto.request.OwnerRequestDto;
import com.plazoleta.api.dto.response.UserResponseDto;

import java.util.List;

public interface IUserHandler {

    void createOwner(OwnerRequestDto ownerRequestDto);

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserByEmail(String email);

    UserResponseDto getUserById(Long id);

    void createEmployee(UserRequestDto userRequestDto);
    void createClient(UserRequestDto userRequestDto);
}