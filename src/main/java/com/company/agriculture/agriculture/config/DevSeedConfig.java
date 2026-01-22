package com.company.agriculture.agriculture.config;

import com.company.agriculture.agriculture.model.UserAccount;
import com.company.agriculture.agriculture.model.UserRole;
import com.company.agriculture.agriculture.repository.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DevSeedConfig {

    @Bean
    CommandLineRunner seedAdmin(UserAccountRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.existsByUsername("admin")) return;

            var a = new UserAccount();
            a.setUsername("admin");
            a.setPasswordHash(encoder.encode("admin123"));
            a.setRole(UserRole.ROLE_ADMIN);
            repo.save(a);
        };
    }
}
