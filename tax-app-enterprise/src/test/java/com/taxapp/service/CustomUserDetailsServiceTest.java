package com.taxapp.service;


import static org.mockito.Mockito.when;


import java.util.Optional;



import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import com.taxapp.entity.User;

import com.taxapp.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepo;

    @InjectMocks
    private CustomUserDetailsService service;

    @Test
    void shouldLoadUserByUsername() {
        User user = new User();
        user.setUsername("admin");
        user.setPasswordHash("password");

        when(userRepo.findByUsername("admin")).thenReturn(Optional.of(user));

        var result = service.loadUserByUsername("admin");

        assertNotNull(result);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        when(userRepo.findByUsername("test")).thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> service.loadUserByUsername("test"));
    }
}
