package com.demoauth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    protected SecurityFilterChain httpSecurity(HttpSecurity http) throws Exception {
        http.formLogin().disable();

        http.csrf().disable();

        http.headers().frameOptions().sameOrigin();

        http.authorizeRequests().anyRequest().permitAll();

        return http.build();
    }
}
