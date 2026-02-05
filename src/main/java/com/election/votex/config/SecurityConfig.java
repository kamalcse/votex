package com.election.votex.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Admin URLs need login
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // Everything else is public
                        .anyRequest().permitAll()
                )
                // Enable login only when needed
                .formLogin(form -> form
                        .loginPage("/login")   // optional custom login page
                        .permitAll()
                )
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}
