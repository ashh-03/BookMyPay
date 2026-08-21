//---this whole commented out because its a duplicattion of code...
//----we already filtering in gateway using global filter implementation....

//package org.bookmypay.userservice.filter;
//
//
//
//
//
//
//import io.jsonwebtoken.ExpiredJwtException;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import lombok.RequiredArgsConstructor;
//import org.bookmypay.userservice.service.CustomUserDetailsService;
//import org.bookmypay.userservice.service.JwtService;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//@RequiredArgsConstructor
////---its uses onceperrequest implementation because it uses servlet not webflux
//public class JwtAuthFilter
//        extends OncePerRequestFilter {
//
//
//    private final JwtService jwtService;
//
//
//    private final CustomUserDetailsService userDetailsService;
//
//    @Override
//    protected void doFilterInternal(
//
//            HttpServletRequest request,
//
//            HttpServletResponse response,
//
//            FilterChain filterChain
//
//    ) throws ServletException, IOException {
//
//
//
//        System.out.println("JWT Filter Called");
//
//        String authHeader =
//                request.getHeader("Authorization");
//
//        if (authHeader == null ||
//                !authHeader.startsWith("Bearer ")) {
//
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        String token =
//                authHeader.substring(7);
//
//
//
//
//        String username;
//
//        try {
//
//            username =
//                    jwtService.extractUsername(token);
//            System.out.println(username);
//
//        } catch (ExpiredJwtException e) {
//
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//
//            response.getWriter().write("JWT Token Expired");
//
//            return;
//        }
//
//
//
//
//
//
//        if (username != null &&
//                SecurityContextHolder
//                        .getContext()
//                        .getAuthentication() == null) {
//
//            UserDetails userDetails =
//                    userDetailsService
//                            .loadUserByUsername(username);
//
//            if (jwtService.isTokenValid(
//                    token,
//                    userDetails
//            )) {
//
//                UsernamePasswordAuthenticationToken authToken =
//                        new UsernamePasswordAuthenticationToken(
//
//                                userDetails,
//
//                                null,
//
//                                userDetails.getAuthorities()
//                        );
//
//                authToken.setDetails(
//                        new WebAuthenticationDetailsSource()
//                                .buildDetails(request)
//                );
//
//                System.out.println("AUTHENTICATED" + username);
//                System.out.println(userDetails.getAuthorities());
//
//                SecurityContextHolder
//                        .getContext()
//                        .setAuthentication(authToken);
//
//                System.out.println("AUTHENTICATED" );
//            }
//        }
//
//        filterChain.doFilter(request, response);
//
//
//        System.out.println("JWT FILTER EXECUTED");
//    }
//
//}
