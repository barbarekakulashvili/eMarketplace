package com.example.marketplace.service;

import com.example.marketplace.entity.User;
import com.example.marketplace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.apache.commons.validator.routines.EmailValidator;

import java.time.LocalDate;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User user) {
        if(user.getUsername() == null ||
                !user.getUsername()
                        .matches("^[a-zA-Z0-9]{8,20}$")) {

            throw new RuntimeException(
                    "Username must contain only letters and digits and be 8-20 characters long"
            );
        }

        if (user.getPassword() == null ||
                !user.getPassword().matches("^[a-zA-Z0-9]{8,}$")) {

            throw new RuntimeException(
                    "Password must be at least 8 characters and contain only letters and numbers"
            );
        }

        EmailValidator validator = EmailValidator.getInstance();

        if (user.getEmail() == null || !validator.isValid(user.getEmail())) {
            throw new RuntimeException("Invalid email format");
        }

        if (user.getBirthday() == null ||
                user.getBirthday().isAfter(LocalDate.now().minusYears(13))) {
            throw new RuntimeException("User must be older than 13");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public User login(String usernameOrEmail, String password) {
        User user = userRepository
                .findByUsernameOrEmail(usernameOrEmail, usernameOrEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }

        return user;
    }
}