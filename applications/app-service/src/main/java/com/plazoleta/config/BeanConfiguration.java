package com.plazoleta.config;

import com.plazoleta.jpa.adapter.RoleJpaAdapter;
import com.plazoleta.jwtprovider.JwtTokenAdapter;
import com.plazoleta.model.auth.gateways.ITokenPort;
import org.springframework.beans.factory.annotation.Value;
import com.plazoleta.jpa.adapter.UserJpaAdapter;
import com.plazoleta.jpa.mapper.IRoleEntityMapper;
import com.plazoleta.jpa.mapper.IUserEntityMapper;
import com.plazoleta.jpa.repository.IRoleRepository;
import com.plazoleta.jpa.repository.IUserRepository;
import com.plazoleta.model.role.gateways.IRolePersistencePort;
import com.plazoleta.model.user.gateways.IAuthPasswordEncoderPort;
import com.plazoleta.model.user.gateways.IUserPersistencePort;
import com.plazoleta.passwordencoder.AuthBcryptAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Los casos de uso (UserUseCase, RoleUseCase) los registra UseCasesConfig
 * automaticamente; aqui solo se crean los adaptadores que implementan los gateways.
 */
@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final IUserRepository userRepository;
    private final IUserEntityMapper userEntityMapper;
    private final IRoleRepository roleRepository;
    private final IRoleEntityMapper roleEntityMapper;

    @Bean
    public IAuthPasswordEncoderPort authPasswordEncoderPort() {
        return new AuthBcryptAdapter(encoder());
    }
    @Bean
    public PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public IUserPersistencePort userPersistencePort() {
        return new UserJpaAdapter(userRepository, userEntityMapper);
    }

    @Bean
    public ITokenPort tokenPort(@Value("${jwt.secret}") String secret,
                                @Value("${jwt.expiration}") long expirationMs) {
        return new JwtTokenAdapter(secret, expirationMs);
    }

    @Bean
    public IRolePersistencePort rolePersistencePort() { return  new RoleJpaAdapter(roleRepository, roleEntityMapper);}

}
