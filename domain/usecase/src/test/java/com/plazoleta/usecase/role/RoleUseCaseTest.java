package com.plazoleta.usecase.role;

import com.plazoleta.model.role.Role;
import com.plazoleta.model.role.RolesEnum;
import com.plazoleta.model.role.gateways.IRolePersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoleUseCaseTest {

    @Mock
    private IRolePersistencePort rolePersistencePort;

    @InjectMocks
    private RoleUseCase roleUseCase;

    private Role role() {
        Role role = new Role();
        role.setName("ROLE_OWNER");
        role.setDescription("Propietario");
        return role;
    }

    @Test
    void getAllRoles_shouldReturnRolesFromPersistence() {
        List<Role> roles = List.of(
                new Role(1L, "ROLE_ADMIN", "System administrator"),
                new Role(2L, "ROLE_OWNER", "Restaurant owner"));
        when(rolePersistencePort.getAllRoles()).thenReturn(roles);

        List<Role> result = roleUseCase.getAllRoles();

        assertEquals(roles, result);
    }

    @Test
    void getRoleByName_shouldReturnNameRole() {
        Role role = role();
        when(rolePersistencePort.getRoleByName(role.getName())).thenReturn(role);

        Role result = roleUseCase.getRoleByName(role.getName());

        assertEquals(role, result);
    }

    @Test
    void createMissingRoles_shouldSaveAllRoles_whenNoneExist() {
        when(rolePersistencePort.existsRoleByName(anyString())).thenReturn(false);
        ArgumentCaptor<Role> roleCaptor = ArgumentCaptor.forClass(Role.class);

        roleUseCase.createMissingRoles();

        verify(rolePersistencePort, times(4)).saveRole(roleCaptor.capture());
        List<String> savedNames = roleCaptor.getAllValues().stream()
                .map(Role::getName)
                .toList();
        assertEquals(List.of("ROLE_ADMIN", "ROLE_OWNER", "ROLE_EMPLOYEE", "ROLE_CLIENT"), savedNames);
    }

    @Test
    void createMissingRoles_shouldNotSaveAnyRole_whenAllExist() {
        when(rolePersistencePort.existsRoleByName(anyString())).thenReturn(true);

        roleUseCase.createMissingRoles();

        verify(rolePersistencePort, times(4)).existsRoleByName(anyString());
        verify(rolePersistencePort, never()).saveRole(any());
    }

}