package com.plazoleta.model.role.gateways;

import com.plazoleta.model.role.Role;

import java.util.List;

public interface IRolePersistencePort {

    List<Role> getAllRoles();

    Role getRoleByName(String name);

    boolean existsRoleByName(String name);

    void saveRole(Role role);
}
