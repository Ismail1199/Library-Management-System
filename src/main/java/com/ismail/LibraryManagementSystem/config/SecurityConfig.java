package com.ismail.LibraryManagementSystem.config;

import com.ismail.LibraryManagementSystem.service.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsService;

    public SecurityConfig(UserDetailsServiceImpl userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .userDetailsService(userDetailsService)

                .authorizeHttpRequests(auth -> auth

                        // Public endpoint
                        .requestMatchers(HttpMethod.POST, "/users/register")
                        .permitAll()

                        // Books
                        .requestMatchers(HttpMethod.GET, "/books/**")
                        .hasAnyRole("USER", "LIBRARIAN", "ADMIN")

                        .requestMatchers(HttpMethod.POST, "/books/**")
                        .hasAnyRole("LIBRARIAN", "ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/books/**")
                        .hasAnyRole("LIBRARIAN", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/books/**")
                        .hasRole("ADMIN")

                        // Libraries
                        .requestMatchers(HttpMethod.GET, "/libraries/**")
                        .hasAnyRole("USER", "LIBRARIAN", "ADMIN")

                        .requestMatchers(HttpMethod.POST, "/libraries")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/libraries/*/books/*")
                        .hasAnyRole("LIBRARIAN","ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/libraries/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/libraries/**")
                        .hasRole("ADMIN")

                        // Everything else requires authentication
                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }
}