package com.plazoleta.usecase.user;

import com.plazoleta.model.exception.BirthdateNullException;
import com.plazoleta.model.exception.OwnerIsAMinorException;
import com.plazoleta.model.exception.RoleNotFoundException;
import com.plazoleta.model.role.Role;
import com.plazoleta.model.role.gateways.IRolePersistencePort;
import com.plazoleta.model.user.User;
import com.plazoleta.model.user.gateways.IAuthPasswordEncoderPort;
import com.plazoleta.model.user.gateways.IUserPersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserUseCaseTest {

    @Mock
    private IUserPersistencePort userPersistencePort;

    @Mock
    private IAuthPasswordEncoderPort authPasswordEncoderPort;

    @Mock
    private IRolePersistencePort rolePersistencePort;

    @InjectMocks
    private UserUseCase userUseCase;


    private User userBornOn(LocalDate birthdate) {
        User user = new User();
        user.setName("David");
        user.setEmail("david@email.com");
        user.setBirthdate(birthdate);
        user.setPassword("secret123");
        return user;
    }

    private User adminUser() {
        User admin = new User();
        admin.setName("Admin");
        admin.setEmail("admin@email.com");
        admin.setPassword("adminPass");
        return admin;
    }


    @Test
    void shouldCreateOwnerWithEncodedPassword() {
        // Arrange / Preparar
        User user = userBornOn(LocalDate.now().minusYears(30));
        Role owenerRole = new Role(2L, "ROLE_OWNER", "Propietario");
        when(rolePersistencePort.getRoleByName("ROLE_OWNER")).thenReturn(owenerRole);
        when(authPasswordEncoderPort.encodePassword("secret123")).thenReturn("encoded123");

        // Act / Actuar
        userUseCase.createOwner(user);

        // Assert / Verificar
        assertEquals(owenerRole, user.getRole());
        assertEquals("encoded123", user.getPassword());
        verify(userPersistencePort).createOwner(user);
    }

    @Test
    void createOwner_shouldThrowUnderageUserException_whenUserIsUnderage() {
        User user = userBornOn(LocalDate.now().minusYears(10));
        when(rolePersistencePort.getRoleByName("ROLE_OWNER")).thenReturn(new Role(2L, "ROLE_OWNER", "Propietario"));

        assertThrows(OwnerIsAMinorException.class, () -> userUseCase.createOwner(user));

        verify(authPasswordEncoderPort, never()).encodePassword(anyString());
        verify(userPersistencePort, never()).createOwner(any());
    }

    @Test
    void shouldCreateOwner_whenUserTurns18Today() {
        User user = userBornOn(LocalDate.now().minusYears(18));
        Role owenerRole = new Role(2L, "ROLE_OWNER", "Propietario");
        when(rolePersistencePort.getRoleByName("ROLE_OWNER")).thenReturn(owenerRole);
        when(authPasswordEncoderPort.encodePassword("secret123")).thenReturn("encoded123");

        userUseCase.createOwner(user);

        assertEquals(owenerRole, user.getRole());
        assertEquals("encoded123", user.getPassword());
        verify(userPersistencePort).createOwner(user);
    }

    @Test
    void whenUserTurns18Tomorrow() {
        User user = userBornOn(LocalDate.now().minusYears(18).plusDays(1));
        Role owenerRole = new Role(2L, "ROLE_OWNER", "Propietario");
        when(rolePersistencePort.getRoleByName("ROLE_OWNER")).thenReturn(owenerRole);

        assertThrows(OwnerIsAMinorException.class, () -> userUseCase.createOwner(user));

        verify(authPasswordEncoderPort, never()).encodePassword(anyString());
        verify(userPersistencePort, never()).createOwner(any());
    }

    @Test
    void whenBirthdateIsNull() {
        User user = userBornOn(null);
        Role owenerRole = new Role(2L, "ROLE_OWNER", "Propietario");
        when(rolePersistencePort.getRoleByName("ROLE_OWNER")).thenReturn(owenerRole);

        assertThrows(BirthdateNullException.class, () -> userUseCase.createOwner(user));

        verify(authPasswordEncoderPort, never()).encodePassword(anyString());
        verify(userPersistencePort, never()).createOwner(any());
    }

    @Test
    void createAdminIfNotExists_shouldDoNothing_whenAdminAlreadyExists() {
        User admin = adminUser();
        when(userPersistencePort.existsUserByEmail("admin@email.com")).thenReturn(true);

        userUseCase.createAdminIfNotExists(admin);

        verify(rolePersistencePort, never()).getRoleByName(anyString());
        verify(authPasswordEncoderPort, never()).encodePassword(anyString());
        verify(userPersistencePort, never()).createOwner(any());
        assertNull(admin.getRole());
    }

    @Test
    void createAdminIfNotExists_shouldThrowRoleNotFoundException_whenAdminRoleDoesNotExist() {
        User admin = adminUser();
        when(userPersistencePort.existsUserByEmail("admin@email.com")).thenReturn(false);
        when(rolePersistencePort.getRoleByName("ROLE_ADMIN")).thenReturn(null);

        assertThrows(RoleNotFoundException.class,  () -> userUseCase.createAdminIfNotExists(admin));

        verify(authPasswordEncoderPort, never()).encodePassword(anyString());
        verify(userPersistencePort, never()).createOwner(any());
    }

    @Test
    void createAdminIfNotExists_shouldSaveAdminWithAdminRoleAndEncodedPassword_whenAdminDoesNotExist() {
        User admin = adminUser();
        Role adminRole = new Role(1L, "ROLE_ADMIN", "Administrador");
        when(userPersistencePort.existsUserByEmail("admin@email.com")).thenReturn(false);
        when(rolePersistencePort.getRoleByName("ROLE_ADMIN")).thenReturn(adminRole);
        when(authPasswordEncoderPort.encodePassword("adminPass")).thenReturn("encodedAdminPass");

        userUseCase.createAdminIfNotExists(admin);

        assertEquals(adminRole, admin.getRole());
        assertEquals("encodedAdminPass", admin.getPassword());
        verify(userPersistencePort).createOwner(admin);
    }

    @Test
    void getAllUsers_shouldReturnUsersFromPersistence() {
        List<User> users = List.of(userBornOn(LocalDate.now().minusYears(25)), adminUser());
        when(userPersistencePort.getAllUsers()).thenReturn(users);

        List<User> result = userUseCase.getAllUsers();

        assertEquals(users, result);
    }

    @Test
    void createOwner_shouldThrowRoleNotFoundException_whenOwnerRoleDoesNotExist() {
        User user = userBornOn(LocalDate.now().minusYears(30));
        when(rolePersistencePort.getRoleByName("ROLE_OWNER")).thenReturn(null);

        assertThrows(RoleNotFoundException.class, () -> userUseCase.createOwner(user));

        verify(authPasswordEncoderPort, never()).encodePassword(anyString());
        verify(userPersistencePort, never()).createOwner(any());
    }

    @Test
    void getUserByEmail_shouldReturnUserFromPersistence() {
        User user = userBornOn(LocalDate.now().minusYears(25));
        when(userPersistencePort.getUserByEmail("david@email.com")).thenReturn(user);

        User result = userUseCase.getUserByEmail("david@email.com");

        assertEquals(user, result);
    }


    @Test
    void getUserById_shouldReturnUserFromPersistence() {
        User user = userBornOn(LocalDate.now().minusYears(25));
        when(userPersistencePort.getUserById(1L)).thenReturn(user);

        User result = userUseCase.getUserById(1L);

        assertEquals(user, result);
    }

    @Test
    void createEmployee_shouldCreateEmployeeWithEncodedPassword() {
        User user = userBornOn(LocalDate.now().minusYears(30));
        Role employeeRole = new Role(3L, "ROLE_EMPLOYEE", "Empleado");
        when(rolePersistencePort.getRoleByName("ROLE_EMPLOYEE")).thenReturn(employeeRole);
        when(authPasswordEncoderPort.encodePassword("secret123")).thenReturn("encoded123");

        userUseCase.createEmployee(user);

        assertEquals(employeeRole, user.getRole());
        assertEquals("encoded123", user.getPassword());
        verify(userPersistencePort).createEmployee(user);
    }

    @Test
    void createClient_shouldCreateClientWithEncodedPassword() {
        User user = userBornOn(LocalDate.now().minusYears(25));
        Role clientRole = new Role(4L, "ROLE_CLIENT", "Cliente");
        when(rolePersistencePort.getRoleByName("ROLE_CLIENT")).thenReturn(clientRole);
        when(authPasswordEncoderPort.encodePassword("secret123")).thenReturn("encoded123");

        userUseCase.createClient(user);

        assertEquals(clientRole, user.getRole());
        assertEquals("encoded123", user.getPassword());
        verify(userPersistencePort).createClient(user);
    }
}