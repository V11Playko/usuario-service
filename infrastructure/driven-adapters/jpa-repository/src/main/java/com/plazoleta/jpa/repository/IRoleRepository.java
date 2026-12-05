package com.plazoleta.jpa.repository;

import com.plazoleta.jpa.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRoleRepository extends JpaRepository<RoleEntity, Long> {

    RoleEntity findByName(String name);

    boolean existsByName(String name);
}
