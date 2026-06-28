package com.example.marketplace.helper;

import com.example.marketplace.entity.User;
import com.example.marketplace.repository.UserRepository;
import com.example.marketplace.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Spy
    private UserService spyService;

    @InjectMocks
    private UserService userService;

    @Test
    void testRegister() {

        User user = new User();
        user.setUsername("username1");
        user.setPassword("password1");
        user.setEmail("test@test.com");
        user.setBirthday(LocalDate.now().minusYears(15));
        when(passwordEncoder.encode("password1")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        User result = userService.register(user);
        assertNotNull(result);
        assertEquals("username1", result.getUsername());
        assertEquals("encodedPassword", result.getPassword());
        verify(passwordEncoder).encode("password1");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testLogin() {
        User user = new User();
        user.setUsername("username1");
        user.setEmail("test@test.com");
        user.setPassword("encodedPassword");
        when(userRepository.findByUsernameOrEmail("username1", "username1")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password1", "encodedPassword")).thenReturn(true);
        User result = userService.login("username1", "password1");
        assertNotNull(result);
        assertEquals("username1", result.getUsername());
        verify(userRepository).findByUsernameOrEmail("username1", "username1");
        verify(passwordEncoder).matches("password1", "encodedPassword");
    }

    @Test
    void userNotFound() {

        when(userRepository.findByUsernameOrEmail("user", "user")).thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.login("user", "password"));
        assertEquals("User not found", exception.getMessage());
        verify(userRepository).findByUsernameOrEmail("user", "user");
    }

    @Test
    void wrongPassword() {
        User user = new User();
        user.setPassword("encodedPassword");
        when(userRepository.findByUsernameOrEmail("user", "user")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong", "encodedPassword")).thenReturn(false);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.login("user", "wrong"));
        assertEquals("Wrong password", exception.getMessage());
        verify(userRepository).findByUsernameOrEmail("user", "user");
        verify(passwordEncoder).matches("wrong", "encodedPassword");
    }

    @Test
    void databaseError() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("password1");
        user.setEmail("test@test.com");
        user.setBirthday(LocalDate.now().minusYears(15));
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenThrow(new RuntimeException("Database error"));
        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.register(user));
        assertEquals("Database error", exception.getMessage());
        verify(userRepository).save(any(User.class));
    }
}