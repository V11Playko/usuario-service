package com.plazoleta.jpa.adapter;

import com.plazoleta.jpa.entity.RoleEntity;
import com.plazoleta.jpa.mapper.IRoleEntityMapper;
import com.plazoleta.jpa.repository.IRoleRepository;
import com.plazoleta.model.exception.NoDataFoundException;
import com.plazoleta.model.role.Role;
import com.plazoleta.model.role.gateways.IRolePersistencePort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class RoleJpaAdapter implements IRolePersistencePort {

    private final IRoleRepository roleRepository;
    private final IRoleEntityMapper roleEntityMapper;

    @Override
    public List<Role> getAllRoles() {
        List<RoleEntity> roleEntityList = roleRepository.findAll();
        if (roleEntityList.isEmpty()) {
            throw new NoDataFoundException();
        }
        return roleEntityMapper.toRoleList(roleEntityList);
    }

    @Override
    public Role getRoleByName(String name) {
        return roleEntityMapper.toRole(roleRepository.findByName(name));
    }

    @Override
    public boolean existsRoleByName(String name) {
        return roleRepository.existsByName(name);
    }

    @Override
    public void saveRole(Role role) {
        roleRepository.save(roleEntityMapper.toRoleEntity(role));
    }
}
