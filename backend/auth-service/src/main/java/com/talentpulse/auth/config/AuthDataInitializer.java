package com.talentpulse.auth.config;

import com.talentpulse.auth.entity.Role;
import com.talentpulse.auth.entity.User;
import com.talentpulse.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class AuthDataInitializer {

    @Bean
    public CommandLineRunner initDefaultUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String defaultPassword = passwordEncoder.encode("password123");

            List<User> initialUsers = List.of(
                new User("Demo Recruiter", "recruiter@talentpulse.com", defaultPassword, Role.RECRUITER),
                new User("Demo Job Seeker", "seeker@talentpulse.com", defaultPassword, Role.JOB_SEEKER),
                new User("Demo Administrator", "admin@talentpulse.com", defaultPassword, Role.ADMIN),
                new User("Recruiter Test", "recruiter.test@example.com", defaultPassword, Role.RECRUITER),
                new User("Demo Recruiter 2026", "demo.recruiter2026@example.com", defaultPassword, Role.RECRUITER)
            );

            for (User u : initialUsers) {
                if (!userRepository.existsByEmail(u.getEmail())) {
                    userRepository.save(u);
                }
            }
        };
    }
}
