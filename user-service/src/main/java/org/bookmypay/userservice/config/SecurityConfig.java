package org.bookmypay.userservice.config;

import lombok.RequiredArgsConstructor;
//import org.bookmypay.userservice.filter.JwtAuthFilter;
//import org.bookmypay.userservice.filter.ForwardedAuthenticationFilter;
//import org.bookmypay.userservice.filter.GatewaySecurityFilter;
//import org.bookmypay.userservice.security.CustomAccessDeniedHandler;
//import org.bookmypay.userservice.security.JwtAuthenticationEntryPoint;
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
//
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

                .authorizeHttpRequests(auth -> auth

//                        .requestMatchers("/signup",
//                                "/login")
//                        .permitAll()
//
//                        .requestMatchers("/admin/**")
//                        .hasRole("ADMIN")
//
//                        .requestMatchers("/user/**")
//                        .hasAnyRole("USER","ADMIN")

                                //--like we used authoities then we can do this.....

                                .requestMatchers(
//                                        "/users/auth/register",
//                                        "/users/auth/login"
//                                        ,"/refresh"
//                                        ,"/oauth2/**"
//                                        ,"/login/oauth2/**"
//                                        ,"/test-email"
                                        "/users/auth/**"
                                )
                                .permitAll()
                                .requestMatchers("/users/profile/**")
                                .hasAnyRole("ADMIN" , "USER")
                                .requestMatchers("/users/username/profile")
                                .hasRole("USER")
                                .requestMatchers("/users/userContext/profile")
                                .hasRole("ADMIN")
                                .requestMatchers("/users/me")
                                .hasRole("ADMIN")

//                                .requestMatchers("/users/movies/**")
//                                .hasRole("USER")
//                                .requestMatchers("/users/trains/**")
//                                .hasRole("USER")
//                                .requestMatchers("/users/payments/**")
//                                .hasRole("USER")


                                //--------we using pre-authorise thats why commented out---------
//           Allowing this to make the security MIX (@Preauthorise and hasAuthority and role)

                                //-----------using @Preauthorise using role(no need to uncomment) ----------

//                                .requestMatchers("/permission/profile")
//                                .hasAuthority("READ_PROFILE")


//
                                //----------using Authority/ permission(need to uncomment)----------------

//                                .requestMatchers("/permission/delete")
//                                .hasAuthority("DELETE_USER")
//
////

                                //--------------using role (need to uncomment)---------------

//                                .requestMatchers("/permission/update")
////                                .hasAuthority("UPDATE_USER")
//                                .hasRole("USER")
////

                                //-----------using @Preauthorise with Authority/permission (no need to uncomment)----------
//                                .requestMatchers("/permission/create")
//                                .hasAuthority("CREATE_USER")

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