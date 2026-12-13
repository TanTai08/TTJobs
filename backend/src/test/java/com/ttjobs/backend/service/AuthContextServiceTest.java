package com.ttjobs.backend.service;

import com.ttjobs.backend.entity.User;
import com.ttjobs.backend.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthContextServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthContextService authContextService;

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void requireCurrentUser_shouldThrowUnauthorized_whenContextHasNoAuthentication() {
        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> authContextService.requireCurrentUser()
        );

        assertEquals(401, ex.getStatusCode().value());
        verifyNoInteractions(userRepository);
    }

    @Test
    void requireCurrentUser_shouldReturnUser_whenPrincipalMatchesAccount() {
        User user = new User();
        user.setId(5L);
        user.setEmail("alice@ttjobs.vn");
        user.setRole(User.Role.CANDIDATE);

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("alice@ttjobs.vn", null, List.of())
        );
        when(userRepository.findByEmail("alice@ttjobs.vn")).thenReturn(Optional.of(user));

        User result = authContextService.requireCurrentUser();

        assertSame(user, result);
    }

    @Test
    void requireCurrentUser_shouldThrowUnauthorized_whenPrincipalNotInDatabase() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("ghost@ttjobs.vn", null, List.of())
        );
        when(userRepository.findByEmail("ghost@ttjobs.vn")).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> authContextService.requireCurrentUser()
        );

        assertEquals(401, ex.getStatusCode().value());
    }

    @Test
    void getCurrentUserOptional_shouldReturnEmpty_forAnonymousUserOrMissingAuth() {
        assertTrue(authContextService.getCurrentUserOptional().isEmpty());

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("anonymousUser", null, List.of())
        );
        assertTrue(authContextService.getCurrentUserOptional().isEmpty());
        verifyNoInteractions(userRepository);
    }

    @Test
    void getCurrentUserOptional_shouldReturnUser_whenAuthenticated() {
        User recruiter = new User();
        recruiter.setId(8L);
        recruiter.setEmail("hr@ttjobs.vn");
        recruiter.setRole(User.Role.RECRUITER);

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("hr@ttjobs.vn", null, List.of())
        );
        when(userRepository.findByEmail("hr@ttjobs.vn")).thenReturn(Optional.of(recruiter));

        Optional<User> result = authContextService.getCurrentUserOptional();

        assertTrue(result.isPresent());
        assertEquals(8L, result.get().getId());
    }

    @Test
    void isAdmin_shouldReturnTrueOnlyForAdminRole() {
        User admin = new User();
        admin.setRole(User.Role.ADMIN);
        User candidate = new User();
        candidate.setRole(User.Role.CANDIDATE);

        assertTrue(authContextService.isAdmin(admin));
        assertFalse(authContextService.isAdmin(candidate));
    }
}
