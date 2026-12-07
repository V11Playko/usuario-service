package com.plazoleta.api.handler.impl;

import com.plazoleta.api.dto.request.CreateEmployeeRequestDto;
import com.plazoleta.api.dto.request.UserRequestDto;
import com.plazoleta.api.dto.response.UserResponseDto;
import com.plazoleta.api.handler.IUserHandler;
import com.plazoleta.api.mapper.IUserRequestMapper;
import com.plazoleta.api.mapper.IUserResponseMapper;
import com.plazoleta.usecase.api.IUserServicePort;
import com.plazoleta.model.user.User;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserHandler implements IUserHandler {

    private final IUserServicePort userServicePort;
    private final IUserRequestMapper userRequestMapper;
    private final IUserResponseMapper userResponseMapper;

    @Override
    public void createOwner(UserRequestDto UserRequestDto) {
        User user = userRequestMapper.toUser(UserRequestDto);
        userServicePort.createOwner(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userResponseMapper.toResponseList(userServicePort.getAllUsers());
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        return userResponseMapper.toResponse(userServicePort.getUserByEmail(email));
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        return userResponseMapper.toResponse(userServicePort.getUserById(id));
    }

    @Override
    public void createEmployee(CreateEmployeeRequestDto createEmployeeRequestDto) {
        User user = userRequestMapper.toEmployee(createEmployeeRequestDto);
        userServicePort.createEmployee(user);
    }

}