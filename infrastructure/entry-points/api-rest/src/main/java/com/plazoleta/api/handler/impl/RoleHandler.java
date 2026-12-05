package com.plazoleta.api.handler.impl;

import com.plazoleta.api.dto.response.RoleResponseDto;
import com.plazoleta.api.handler.IRoleHandler;
import com.plazoleta.api.mapper.IRoleResponseMapper;
import com.plazoleta.usecase.api.IRoleServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleHandler implements IRoleHandler {

    private final IRoleServicePort roleServicePort;
    private final IRoleResponseMapper roleResponseMapper;

    @Override
    public List<RoleResponseDto> getAllRoles() {
        return roleResponseMapper.toResponseList(roleServicePort.getAllRoles());
    }

    @Override
    public RoleResponseDto getRoleByName(String name) {
        return roleResponseMapper.toResponse(roleServicePort.getRoleByName(name));
    }
}
