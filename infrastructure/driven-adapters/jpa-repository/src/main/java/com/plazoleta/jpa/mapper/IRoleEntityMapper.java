package com.plazoleta.jpa.mapper;

import com.plazoleta.jpa.entity.RoleEntity;
import com.plazoleta.model.role.Role;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface IRoleEntityMapper {

    List<Role> toRoleList(List<RoleEntity> roleEntityList);

    Role  toRole(RoleEntity roleEntity);
    RoleEntity toRoleEntity(Role role);
}
