package com.bookmypay.gateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
public class SecurityConfig {

//    private final JwtAuthenticationEntryPoint
//            authenticationEntryPoint;
//
//    private final CustomAccessDeniedHandler
//            accessDeniedHandler;


    @Bean
    SecurityWebFilterChain securityWebFilterChain(
            ServerHttpSecurity http
    ){

        return http

                .csrf(
                        ServerHttpSecurity.CsrfSpec::disable
                )

//                .exceptionHandling(ex -> ex
//
//                        //-----------401 (not authenticated)------------
//                        .authenticationEntryPoint(
//                                authenticationEntryPoint
//                        )
//
//                        //-----------403( un Authorise)----------------
//                        .accessDeniedHandler(
//                                accessDeniedHandler
//                        )
//                )

                .authorizeExchange(exchange -> exchange

                        .pathMatchers("/users/auth/**")
                        .permitAll()

                        .anyExchange()
                        .authenticated()

                )

                .build();

    }

}

