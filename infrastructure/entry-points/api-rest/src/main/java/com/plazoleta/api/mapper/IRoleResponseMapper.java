package com.plazoleta.api.mapper;

import com.plazoleta.api.dto.response.RoleResponseDto;
import com.plazoleta.model.role.Role;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IRoleResponseMapper {

    RoleResponseDto toResponse(Role role);
    List<RoleResponseDto> toResponseList(List<Role> roleList);
}
