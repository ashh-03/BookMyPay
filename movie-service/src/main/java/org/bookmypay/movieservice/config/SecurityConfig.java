package org.bookmypay.movieservice.config;




import lombok.RequiredArgsConstructor;


import org.bookmypay.commonsecurity.filter.ForwardedAuthenticationFilter;
import org.bookmypay.commonsecurity.filter.GatewaySecurityFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;



@Configuration
@RequiredArgsConstructor
public class SecurityConfig {


    private final GatewaySecurityFilter gatewaySecurityFilter;

    private final ForwardedAuthenticationFilter forwardedAuthenticationFilter;



    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {


        http

                .csrf(AbstractHttpConfigurer::disable)

                .formLogin(AbstractHttpConfigurer::disable)

                .httpBasic(AbstractHttpConfigurer::disable)


                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )


                .authorizeHttpRequests(auth -> auth


                        // anyone can view movies
                        .requestMatchers(
                                "/movies"
                        )
                        .permitAll()


                        // user/admin can book
                        .requestMatchers(
                                "/movies/book/**"
                        )
                        .hasAnyRole(
                                "USER",
                                "ADMIN"
                        )


                        // only admin
                        .requestMatchers(
                                "/movies/add/**"
                        )
                        .hasRole(
                                "ADMIN"
                        )
                        // only admin
                        .requestMatchers(
                                "/movies/opt-book"
                        )
                        .hasRole(
                                "ADMIN"
                        )


                        .anyRequest()
                        .authenticated()

                )


                .addFilterBefore(
                        gatewaySecurityFilter,
                        UsernamePasswordAuthenticationFilter.class
                )


                .addFilterAfter(
                        forwardedAuthenticationFilter,
                        GatewaySecurityFilter.class
                );


        return http.build();

    }

}