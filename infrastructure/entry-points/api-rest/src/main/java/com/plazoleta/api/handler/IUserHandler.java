package com.plazoleta.api.handler;

import com.plazoleta.api.dto.request.CreateEmployeeRequestDto;
import com.plazoleta.api.dto.request.UserRequestDto;
import com.plazoleta.api.dto.response.UserResponseDto;

import java.util.List;

public interface IUserHandler {

    void createOwner(UserRequestDto UserRequestDto);

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserByEmail(String email);

    UserResponseDto getUserById(Long id);

    void createEmployee(CreateEmployeeRequestDto createEmployeeRequestDto);
}