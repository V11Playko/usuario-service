package com.plazoleta.usecase.role;

import com.plazoleta.model.role.Role;
import com.plazoleta.model.role.RolesEnum;
import com.plazoleta.model.role.gateways.IRolePersistencePort;
import com.plazoleta.usecase.api.IRoleServicePort;

import java.util.List;

public class RoleUseCase implements IRoleServicePort {

    private final IRolePersistencePort rolePersistencePort;

    public RoleUseCase(IRolePersistencePort rolePersistencePort) {
        this.rolePersistencePort = rolePersistencePort;
    }

    @Override
    public List<Role> getAllRoles() {
        return rolePersistencePort.getAllRoles();
    }

    @Override
    public Role getRoleByName(String name) {
        return rolePersistencePort.getRoleByName(name);
    }

    @Override
    public void createMissingRoles() {
        for (RolesEnum roleEnum : RolesEnum.values()) {
            if (!rolePersistencePort.existsRoleByName(roleEnum.name())) {
                rolePersistencePort.saveRole(new Role(null, roleEnum.name(), roleEnum.getDescription()));
            }
        }
    }
}
