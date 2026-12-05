package com.plazoleta.usecase.api;

import com.plazoleta.model.role.Role;

import java.util.List;

public interface IRoleServicePort {

    List<Role> getAllRoles();

    Role getRoleByName(String name);

    void createMissingRoles();
}
