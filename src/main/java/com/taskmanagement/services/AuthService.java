package com.taskmanagement.services;

import com.taskmanagement.dto.UserDto;
import com.taskmanagement.entities.User;
import com.taskmanagement.enums.UserRole;
import com.taskmanagement.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    private void createAdminUser() {
        User optionalUser = userRepository.findByUserRole(UserRole.ADMIN);

        if (optionalUser == null) {
            User user = new User();
            user.setName("admin");
            user.setEmail("admin@gmail.com");
            user.setUserRole(UserRole.ADMIN);
            user.setPassword(passwordEncoder.encode("admin"));

            userRepository.save(user);
            System.out.println("Created Admin User");
        } else {
            System.out.println("Admin User already exists");
        }
    }

    public UserDto login(UserDto user) {
        Optional<User> dbUser = userRepository.findByEmail(user.getEmail());
        if (dbUser.isPresent() && passwordEncoder.matches(user.getPassword(), dbUser.get().getPassword())) {
            return dbUser.get().getDto();
        } else {
            return null;
        }
    }
}
