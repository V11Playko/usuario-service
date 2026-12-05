package com.plazoleta.api.handler;



import com.plazoleta.api.dto.response.RoleResponseDto;

import java.util.List;

public interface IRoleHandler {
    List<RoleResponseDto> getAllRoles();

    RoleResponseDto getRoleByName(String name);
}
