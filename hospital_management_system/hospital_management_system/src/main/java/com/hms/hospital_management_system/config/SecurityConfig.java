package com.hms.hospital_management_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.hms.hospital_management_system.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authenticationProvider(authenticationProvider())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/login",
                                "/register"
                        ).permitAll()

                        .requestMatchers("/dashboard")
                        .hasAnyRole("ADMIN", "DOCTOR", "RECEPTIONIST")

                        .requestMatchers("/patients-page")
                        .hasAnyRole("ADMIN", "DOCTOR", "RECEPTIONIST")

                        .requestMatchers("/doctors-page")
                        .hasAnyRole("ADMIN", "DOCTOR")

                        .requestMatchers("/appointments-page")
                        .hasAnyRole("ADMIN", "DOCTOR", "RECEPTIONIST")

                        .requestMatchers("/billing-page")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // Reports Page
                        .requestMatchers("/reports")
                        .hasAnyRole("ADMIN", "DOCTOR", "RECEPTIONIST")
                        .requestMatchers("/profile")
.hasAnyRole("ADMIN", "DOCTOR", "RECEPTIONIST")

                        .anyRequest()
                        .authenticated()

                )

                .formLogin(form -> form

                        .loginPage("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error")
                        .permitAll()

                )

                .logout(logout -> logout

                        .logoutSuccessUrl("/login?logout")
                        .permitAll()

                )

                .exceptionHandling(exception -> exception

                        .accessDeniedPage("/access-denied")

                );

        return http.build();
    }
}