package com.example.__nguyentuanvduy.config;

import com.example.__nguyentuanvduy.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

        @Autowired
        private JwtAuthenticationFilter jwtAuthenticationFilter;

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

                http

                                .csrf(csrf -> csrf.disable())
                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                                .authorizeHttpRequests(auth -> auth

                                                // ========== PREFLIGHT (OPTIONS) ==========
                                                .requestMatchers(HttpMethod.OPTIONS, "/**")
                                                .permitAll()

                                                // ========== AUTH ==========
                                                .requestMatchers(
                                                                "/api/auth/**",
                                                                "/api/users/login")
                                                .permitAll()

                                                .requestMatchers(HttpMethod.POST, "/api/users")
                                                .permitAll()

                                                // ========== ORDER FLOW - ALL METHODS ==========
                                                .requestMatchers(HttpMethod.POST, "/api/orders", "/api/orders/**",
                                                                "/api/orderItems/**", "/api/customers/**")
                                                .permitAll()

                                                .requestMatchers(HttpMethod.GET, "/api/orders", "/api/orders/**",
                                                                "/api/orderItems/**", "/api/customers/**")
                                                .permitAll()

                                                .requestMatchers(HttpMethod.PUT, "/api/orders/**",
                                                                "/api/orderItems/**", "/api/customers/**")
                                                .permitAll()

                                                .requestMatchers(HttpMethod.DELETE, "/api/orders/**",
                                                                "/api/orderItems/**", "/api/customers/**")
                                                .permitAll()

                                                // ========== PRODUCTS, CATEGORIES - GET ==========
                                                .requestMatchers(
                                                                HttpMethod.GET,
                                                                "/api/products/**",
                                                                "/api/categories/**",
                                                                "/api/authors/**",
                                                                "/api/publishers/**")
                                                .permitAll()

                                                .requestMatchers(
                                                                "/api/users/**")
                                                .hasRole("ADMIN")

                                                .anyRequest().authenticated())
                                .addFilterBefore(
                                                jwtAuthenticationFilter,
                                                UsernamePasswordAuthenticationFilter.class);

                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }
}
