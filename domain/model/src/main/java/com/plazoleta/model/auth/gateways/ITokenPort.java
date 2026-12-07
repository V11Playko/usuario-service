package com.plazoleta.model.auth.gateways;

import com.plazoleta.model.user.User;

public interface ITokenPort {

    String generateToken(User user);
}
