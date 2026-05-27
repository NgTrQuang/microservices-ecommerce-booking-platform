package com.ntq.auth.repository;

import com.ntq.auth.entity.Role;
import com.ntq.auth.enums.RoleCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByCode(RoleCode code);
}