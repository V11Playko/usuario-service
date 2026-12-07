package com.plazoleta.passwordencoder;

import com.plazoleta.model.user.gateways.IAuthPasswordEncoderPort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

@RequiredArgsConstructor
public class AuthBcryptAdapter implements IAuthPasswordEncoderPort {

    private final PasswordEncoder passwordEncoder;


    @Override
    public String encodePassword(String decodedPassword) {
        return this.passwordEncoder.encode(decodedPassword);
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
