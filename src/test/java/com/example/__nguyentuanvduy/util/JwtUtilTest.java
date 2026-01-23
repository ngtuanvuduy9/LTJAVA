package com.example.__nguyentuanvduy.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setup() {
        jwtUtil = new JwtUtil();

        ReflectionTestUtils.setField(
                jwtUtil,
                "jwtSecret",
                "my-secret-key-for-jwt-token-generation-spring-boot-2025");

        ReflectionTestUtils.setField(
                jwtUtil,
                "jwtExpiration",
                86400000L);
    }

    @Test
    void generateToken_shouldReturnValidToken() {
        String token = jwtUtil.generateToken("admin@test.com", 1L);
        assertNotNull(token);
    }

    @Test
    void validateToken_shouldReturnTrue_forValidToken() {
        String token = jwtUtil.generateToken("admin@test.com", 1L);
        assertTrue(jwtUtil.validateToken(token));
    }

    @Test
    void getEmailFromToken_shouldReturnCorrectEmail() {
        String token = jwtUtil.generateToken("admin@test.com", 1L);
        assertEquals("admin@test.com", jwtUtil.getEmailFromToken(token));
    }

    @Test
    void validateToken_shouldReturnFalse_forInvalidToken() {
        assertFalse(jwtUtil.validateToken("invalid.token"));
    }
}
