package com.capacita_brasil.comnectar.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desabilita proteção contra ataques de form (necessário para o Postman funcionar)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // LIBERA GERAL: Qualquer rota, qualquer pessoa
                );

        return http.build();
    }
}
