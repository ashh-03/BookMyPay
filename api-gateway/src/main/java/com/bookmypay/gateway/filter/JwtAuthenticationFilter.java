package com.bookmypay.gateway.filter;

import com.bookmypay.gateway.config.SecurityRouteConfig;
import com.bookmypay.gateway.security.RouteAuthorizationManager;
import com.bookmypay.gateway.service.JwtService;
import jakarta.ws.rs.core.HttpHeaders;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor

//-implementing global filter because it uses webflux  not servlet
public class JwtAuthenticationFilter
        implements GlobalFilter {

//----this approach 2: to stop direct service access.....
    @Value("${gateway.secret}")
    private String gatewaySecret;

    private final JwtService jwtService;

    //----for role base validation--------
    private final RouteAuthorizationManager authorizationManager;

    //-------hardcoded way----------------------
    //-----because there may /auth/delete we dont want public....
    private static final List<String> PUBLIC_ENDPOINTS =
            List.of(
                    "/users/auth/login",
                    "/users/auth/register"
            );
    //-----this we dont need because i did /users/auth/**--are login and register only



    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain
    ) {


        String path =
                exchange.getRequest()
                        .getURI()
                        .getPath();


        String header =
                exchange.getRequest()
                        .getHeaders()
                        .getFirst(
                                HttpHeaders.AUTHORIZATION
                        );

        //---------hardcoded way------------------

        //-------this is public api--------------------

        //----if matching enpoint found let it pass...

        if (PUBLIC_ENDPOINTS.stream()
                .anyMatch(path::startsWith)) {
            return chain.filter(exchange);
        }


        if (header == null ||
                !header.startsWith("Bearer ")) {

            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED
                    );

            return exchange.getResponse()
                    .setComplete();

        }


        String token =
                header.substring(7);


//-----------because we using RBAC--------(below the hardcoded role base access)
//        if(!jwtService.isTokenValid(token))
//        {
//
//            exchange.getResponse()
//                    .setStatusCode(
//                            HttpStatus.UNAUTHORIZED
//                    );
//
//            return exchange.getResponse()
//                    .setComplete();
//
//        }


//        String username =
//                jwtService.extractUsername(token);
//
//
//        Long userId =
//                jwtService.extractUserId(token);
//
//
//        List<String> roles =
//                jwtService.extractRoles(token);


        //----------------role base access.....----------


        //this will also work....because i made login and register..with /users/auth/**
        //---rest are /users/profile...not /users/auth/ only for public....

//        if(path.contains("/users/auth/"))
//        {
//            return chain.filter(exchange);
//        }


        //--------user access-------------

//        if(
//                authorizationManager.requiresUser(path)
//        )
//        {
//
//            if(!roles.contains("ROLE_USER"))
//            {
//
//                exchange.getResponse()
//                        .setStatusCode(
//                                HttpStatus.FORBIDDEN
//                        );
//
//
//                return exchange.getResponse()
//                        .setComplete();
//
//            }
//
//        }

        //------admin access--------------
        //------if path for admin and its not admin then unauthorized
//        if(
//                authorizationManager.requiresAdmin(path)
//        )
//        {
//
//            if(!roles.contains("ROLE_ADMIN"))
//            {
//
//                exchange.getResponse()
//                        .setStatusCode(
//                                HttpStatus.FORBIDDEN
//                        );
//
//
//                return exchange.getResponse()
//                        .setComplete();
//
//            }
//
//        }
//----------------------- //------Config-based RBAC---------//-------------
        try {


            if(!jwtService.isTokenValid(token)) {


                exchange.getResponse()
                        .setStatusCode(
                                HttpStatus.UNAUTHORIZED
                        );


                return exchange.getResponse()
                        .setComplete();
            }

            //------Config-based RBAC---------

            String username =
                    jwtService.extractUsername(token);



            Long userId =
                    jwtService.extractUserId(token);



            List<String> roles =
                    jwtService.extractRoles(token);


//            List<String> permission =
//                    jwtService.extractPermission(token);


//--------this part is useful...like when we need only admin can access paymet service..
            //---then without redirecting to payment and forbid the request there we stop it here

            if(!hasPermission(path, roles)){


                exchange.getResponse()
                        .setStatusCode(
                                HttpStatus.FORBIDDEN
                        );


                return exchange.getResponse()
                        .setComplete();

            }



//--------------forwarding information....by extracting from token
            ServerWebExchange modifiedExchange =
                    exchange
                            .mutate()
                            .request(
                                    exchange.getRequest()
                                            .mutate()
                                            .header(
                                                    "X-User-Id",
                                                    String.valueOf(userId)
                                            )
                                            .header(
                                                    "X-Username",
                                                    username
                                            )
                                            .header(
                                                    "X-Roles",
                                                    String.join(",", roles)
                                            )
//                                            .header(
//                                                    "X-Permission",
//                                                    String.join(",", permission)
//                                            )
                                            .header(
                                                    "X-Gateway-Secret",
                                                    gatewaySecret
                                            )
                                            .build()
                            )
                            .build();



            return chain.filter(modifiedExchange);



        }
        catch(Exception e){


            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED
                    );


            return exchange.getResponse()
                    .setComplete();

        }


    }







    //--------------config based role accessing---------

    private boolean hasPermission(
            String path,
            List<String> roles
    )
    {

        for(Map.Entry<String,List<String>> entry :
                SecurityRouteConfig.ROLE_RULES.entrySet())
        {


            String securedPath =
                    entry.getKey();


            List<String> allowedRoles =
                    entry.getValue();



            if(path.startsWith(securedPath))
            {


                return roles.stream()
                        .anyMatch(
                                allowedRoles::contains
                        );

            }

        }


        // if no rule found
        // allow request

        return true;
    }

}