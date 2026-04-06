package com.sb.project.authservice.config;

import com.sb.project.authservice.domain.Role;
import com.sb.project.authservice.domain.User;
import com.sb.project.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInit implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("password"));
        Set<Role> roles = new HashSet<>();

        Role role = new Role();
        role.setName("ADMIN");
        roles.add(role);
        admin.setRoles(roles);

        userRepository.save(admin);
    }
}
