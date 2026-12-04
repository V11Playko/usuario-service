package com.plazoleta.user_service.infrastructure.configuration;

import com.plazoleta.user_service.domain.api.IObjectServicePort;
import com.plazoleta.user_service.domain.spi.IObjectPersistencePort;
import com.plazoleta.user_service.domain.usecase.ObjectUseCase;
import com.plazoleta.user_service.infrastructure.out.jpa.adapter.ObjectJpaAdapter;
import com.plazoleta.user_service.infrastructure.out.jpa.mapper.IObjectEntityMapper;
import com.plazoleta.user_service.infrastructure.out.jpa.repository.IObjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final IObjectRepository objectRepository;
    private final IObjectEntityMapper objectEntityMapper;

    @Bean
    public IObjectPersistencePort objectPersistencePort() {
        return new ObjectJpaAdapter(objectRepository, objectEntityMapper);
    }

    @Bean
    public IObjectServicePort objectServicePort() {
        return new ObjectUseCase(objectPersistencePort());
    }
}