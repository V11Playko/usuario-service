package com.plazoleta.jpa.repository;

import com.plazoleta.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByDniNumber(String dniNumber);

    Optional<UserEntity> findById(long id);
}
