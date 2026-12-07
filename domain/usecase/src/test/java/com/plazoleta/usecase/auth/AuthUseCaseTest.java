package com.plazoleta.usecase.auth;

import com.plazoleta.model.auth.gateways.ITokenPort;
import com.plazoleta.model.exception.InvalidCredentialsException;
import com.plazoleta.model.role.Role;
import com.plazoleta.model.user.User;
import com.plazoleta.model.user.gateways.IAuthPasswordEncoderPort;
import com.plazoleta.model.user.gateways.IUserPersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class AuthUseCaseTest {

    @Mock
    private IUserPersistencePort userPersistencePort;

    @Mock
    private IAuthPasswordEncoderPort authPasswordEncoderPort;

    @Mock
    private ITokenPort tokenPort;

    @InjectMocks
    private AuthUseCase authUseCase;

    private User user() {
        User user = new User();
        user.setId(1L);
        user.setEmail("owner@email.com");
        user.setPassword("hashedPassword");
        user.setRole(new Role(2L, "ROLE_OWNER", "Owner"));
        return user;
    }

    @Test
    void login_shouldReturnToken_whenCredentialsAreValid() {
        User user = user();
        when(userPersistencePort.getUserByEmail("owner@email.com")).thenReturn(user);
        when(authPasswordEncoderPort.matches("rawPassword", "hashedPassword")).thenReturn(true);
        when(tokenPort.generateToken(user)).thenReturn("jwt-token");

        String token = authUseCase.login("owner@email.com", "rawPassword");

        assertEquals("jwt-token", token);
    }

    @Test
    void login_shouldThrowInvalidCredentialsException_whenUserDoesNotExist() {
        when(userPersistencePort.getUserByEmail("nobody@email.com")).thenReturn(null);

        assertThrows(InvalidCredentialsException.class,
                () -> authUseCase.login("nobody@email.com", "rawPassword"));

        verify(tokenPort, never()).generateToken(any());
    }

    @Test
    void login_shouldThrowInvalidCredentialsException_whenPasswordDoesNotMatch() {
        when(userPersistencePort.getUserByEmail("owner@email.com")).thenReturn(user());
        when(authPasswordEncoderPort.matches("wrongPassword", "hashedPassword")).thenReturn(false);

        assertThrows(InvalidCredentialsException.class,
                () -> authUseCase.login("owner@email.com", "wrongPassword"));

        verify(tokenPort, never()).generateToken(any());
    }
}
