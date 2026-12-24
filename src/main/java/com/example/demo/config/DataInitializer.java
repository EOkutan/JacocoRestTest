package com.example.demo.config;

import com.example.demo.user.AppUser;
import com.example.demo.user.Role;
import com.example.demo.user.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Uygulama ilk açıldığında bir ADMIN hesabı oluşturur. */
@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final AdminProperties admin;

    public DataInitializer(UserRepository users, PasswordEncoder passwordEncoder, AdminProperties admin) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.admin = admin;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!users.existsByUsername(admin.username())) {
            users.save(new AppUser(admin.username(), passwordEncoder.encode(admin.password()), Role.ADMIN));
        }
    }
}
