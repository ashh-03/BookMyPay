package org.bookmypay.paymentservice.config;



import lombok.RequiredArgsConstructor;
//import org.bookmypay.userservice.filter.JwtAuthFilter;

//import org.bookmypay.paymentservice.filter.ForwardedAuthenticationFilter;
//import org.bookmypay.paymentservice.filter.GatewaySecurityFilter;
//import org.bookmypay.paymentservice.security.CustomAccessDeniedHandler;
//import org.bookmypay.paymentservice.security.JwtAuthenticationEntryPoint;
import org.bookmypay.commonsecurity.filter.ForwardedAuthenticationFilter;
import org.bookmypay.commonsecurity.filter.GatewaySecurityFilter;
import org.bookmypay.commonsecurity.security.CustomAccessDeniedHandler;
import org.bookmypay.commonsecurity.security.JwtAuthenticationEntryPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {


    private final JwtAuthenticationEntryPoint
            authenticationEntryPoint;

    private final CustomAccessDeniedHandler
            accessDeniedHandler;


    private final GatewaySecurityFilter gatewayAuthenticationFilter;
    private final ForwardedAuthenticationFilter forwardedAuthenticationFilter;


//------when lombook is not working then did this
//    public SecurityConfig(
//            CustomAccessDeniedHandler accessDeniedHandler , JwtAuthenticationEntryPoint
//                    authenticationEntryPoint
//    ){
//        this.accessDeniedHandler = accessDeniedHandler;
//        this.authenticationEntryPoint= authenticationEntryPoint;
//    }
//


//    private final OAuth2LoginSuccessHandler
//            oAuth2LoginSuccessHandler;
//
//    private final CustomOAuth2UserService
//            customOAuth2UserService;

//    @Autowired
//    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
//                .oauth2Login(oauth ->
//
//                        oauth.userInfoEndpoint(
//
//                                        userInfo ->
//
//                                                userInfo.userService(
//                                                        customOAuth2UserService
//                                                )
//                                )
//
//                                .successHandler(
//                                        oAuth2LoginSuccessHandler
//                                )
//                )


                //---------this is good for JWT (stateless)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
//
                //-----------OAut2 required httpSession
//                .sessionManagement(session ->
//                        session.sessionCreationPolicy(
//                                SessionCreationPolicy.IF_REQUIRED
//                        )
//                )


                //--------------this is to handle 401 and 403 status-------------

                .exceptionHandling(ex -> ex

                        //-----------401 (not authenticated)------------
                        .authenticationEntryPoint(
                                authenticationEntryPoint
                        )

                        //-----------403( un Authorise)----------------
                        .accessDeniedHandler(
                                accessDeniedHandler
                        )
                )




                //-------------------- this when no roles declared.....

//                .authorizeHttpRequests(auth -> auth
//
//                        .requestMatchers("/login")
//                        .permitAll()
//
//                        .anyRequest()
//                        .authenticated()
//                )
//
                //--------------------- when roles are declared.........

                //---this when same url mapping with different method
//                .authorizeHttpRequests(auth -> auth
//                .requestMatchers(HttpMethod.GET,"/users")
//                .hasAuthority("USER_READ")
//
//                .requestMatchers(HttpMethod.POST,"/users")
//                .hasAuthority("USER_CREATE")
//
//                .requestMatchers(HttpMethod.DELETE,"/users/**")
//                .hasAuthority("USER_DELETE")
//                   )


                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/payments/**")
                        .hasAnyRole("USER","ADMIN")

                        .anyRequest()
                        .authenticated()
                )

//---filter is removed from userservice ,
// now filtering done by gateway api thats why jwtAuthFilter commented out
                .addFilterBefore(
//                        jwtAuthFilter ,
                        //--this filter required so avoid direct service access from random client....
                        //---it compares gateway-secret then process forward
                        gatewayAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )


                .addFilterAfter(
                        forwardedAuthenticationFilter,
                        GatewaySecurityFilter.class
                );



        return http.build();
    }




}