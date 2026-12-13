package com.ttjobs.backend.service;

import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtServiceTest {

    private static final String STRONG_SECRET = "ttjobs-unit-test-strong-secret-key-2026-123456";
    private static final String OTHER_SECRET = "another-different-strong-secret-key-2026-654321";

    @Test
    void generateToken_shouldRoundTripEmailAndRole() {
        MockEnvironment env = new MockEnvironment();
        JwtService jwtService = new JwtService(STRONG_SECRET, env);

        String token = jwtService.generateToken("candidate@ttjobs.vn", "CANDIDATE");

        assertNotNull(token);
        assertEquals("candidate@ttjobs.vn", jwtService.extractEmail(token));
        assertEquals("CANDIDATE", jwtService.extractRole(token));
    }

    @Test
    void extractEmail_shouldThrowJwtException_whenSignedWithDifferentSecret() {
        MockEnvironment env = new MockEnvironment();
        JwtService issuer = new JwtService(STRONG_SECRET, env);
        JwtService verifier = new JwtService(OTHER_SECRET, env);

        String token = issuer.generateToken("user@ttjobs.vn", "RECRUITER");

        assertThrows(JwtException.class, () -> verifier.extractEmail(token));
    }

    @Test
    void validateSecret_shouldThrowInProd_whenSecretIsShortBlankOrDefault() {
        MockEnvironment prodEnv = new MockEnvironment();
        prodEnv.setActiveProfiles("prod");

        assertThrows(IllegalStateException.class, () -> new JwtService("", prodEnv).validateSecret());
        assertThrows(IllegalStateException.class, () -> new JwtService("too-short-secret", prodEnv).validateSecret());
        assertThrows(
                IllegalStateException.class,
                () -> new JwtService("dev-only-change-this-jwt-secret-32chars", prodEnv).validateSecret()
        );
    }

    @Test
    void validateSecret_shouldPass_whenStrongInProdOrRelaxedInDevAndTest() {
        MockEnvironment prodEnv = new MockEnvironment();
        prodEnv.setActiveProfiles("prod");
        assertDoesNotThrow(() -> new JwtService(STRONG_SECRET, prodEnv).validateSecret());

        MockEnvironment devEnv = new MockEnvironment();
        devEnv.setActiveProfiles("dev");
        assertDoesNotThrow(() -> new JwtService("short", devEnv).validateSecret());

        MockEnvironment testEnv = new MockEnvironment();
        testEnv.setActiveProfiles("test");
        assertDoesNotThrow(() -> new JwtService("short", testEnv).validateSecret());
    }
}
