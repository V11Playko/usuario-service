package com.plazoleta.api.handler.impl;

import com.plazoleta.api.dto.request.LoginRequestDto;
import com.plazoleta.api.handler.IAuthHandler;
import com.plazoleta.usecase.api.IAuthServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthHandler implements IAuthHandler {

    private final IAuthServicePort authServicePort;

    @Override
    public String login(LoginRequestDto loginRequestDto) {
        return authServicePort.login(loginRequestDto.getEmail(), loginRequestDto.getPassword());
    }
}
