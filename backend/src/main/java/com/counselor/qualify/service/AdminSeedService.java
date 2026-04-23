package com.counselor.qualify.service;

import com.counselor.qualify.entity.AppUser;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.error.ApiException;
import com.counselor.qualify.repository.AppUserRepository;
import com.counselor.qualify.security.AdminProperties;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AdminSeedService implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminProperties adminProperties;

    public AdminSeedService(
            AppUserRepository userRepository, PasswordEncoder passwordEncoder, AdminProperties adminProperties) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminProperties = adminProperties;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (!adminProperties.isEnabled()) {
            return;
        }
        if (userRepository.countByRole(Role.ADMIN) > 0) {
            return;
        }

        String username = adminProperties.getUsername().trim();
        if (username.isEmpty()) {
            throw ApiException.badRequest("管理员用户名不能为空");
        }
        if (userRepository.existsByUsername(username)) {
            throw ApiException.conflict("初始化管理员失败：用户名已被占用 -> " + username);
        }

        AppUser admin = new AppUser();
        admin.setUsername(username);
        admin.setPassword(passwordEncoder.encode(adminProperties.getPassword()));
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);
        userRepository.save(admin);
    }
}
