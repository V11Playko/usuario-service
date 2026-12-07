package com.plazoleta.api.handler;

import com.plazoleta.api.dto.request.LoginRequestDto;

public interface IAuthHandler {

    String login(LoginRequestDto loginRequestDto);
}
