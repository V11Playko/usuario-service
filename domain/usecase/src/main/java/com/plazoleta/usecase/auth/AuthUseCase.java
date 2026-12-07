package com.plazoleta.usecase.auth;

import com.plazoleta.model.auth.gateways.ITokenPort;
import com.plazoleta.model.exception.InvalidCredentialsException;
import com.plazoleta.model.user.User;
import com.plazoleta.model.user.gateways.IAuthPasswordEncoderPort;
import com.plazoleta.model.user.gateways.IUserPersistencePort;
import com.plazoleta.usecase.api.IAuthServicePort;

public class AuthUseCase implements IAuthServicePort {

    private final IUserPersistencePort userPersistencePort;
    private final IAuthPasswordEncoderPort authPasswordEncoderPort;
    private final ITokenPort tokenPort;

    public AuthUseCase(IUserPersistencePort userPersistencePort, IAuthPasswordEncoderPort authPasswordEncoderPort, ITokenPort tokenPort) {
        this.userPersistencePort = userPersistencePort;
        this.authPasswordEncoderPort = authPasswordEncoderPort;
        this.tokenPort = tokenPort;
    }

    @Override
    public String login(String email, String password) {
        User user = userPersistencePort.getUserByEmail(email);
        if (user == null || !authPasswordEncoderPort.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }
        return tokenPort.generateToken(user);
    }
}
