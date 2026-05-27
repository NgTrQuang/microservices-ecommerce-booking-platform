package com.ntq.auth.config;

import com.ntq.auth.entity.Role;
import com.ntq.auth.enums.RoleCode;
import com.ntq.auth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        if (roleRepository.findByCode(RoleCode.USER).isEmpty()) {
            roleRepository.save(
                    Role.builder()
                            .code(RoleCode.USER)
                            .name("User")
                            .build()
            );
        }
    }
}