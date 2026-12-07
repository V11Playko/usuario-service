package com.plazoleta.model.user.gateways;

public interface IAuthPasswordEncoderPort {

    String encodePassword(String password);

    boolean matches(String rawPassword, String encodedPassword);
}
