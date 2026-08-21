//package org.bookmypay.userservice.filter;
//
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//
//import org.springframework.security.core.context.SecurityContextHolder;
//
//import org.springframework.stereotype.Component;
//
//import org.springframework.web.filter.OncePerRequestFilter;
//
//
//import java.io.IOException;
//import java.util.Arrays;
//import java.util.List;
//
//
//
////-------------authfilter is responsible to access mapping on the rolebased...
////---------and authfilter grant authority which go to database for role table...and get roles from there
////--------then add in securitycontextholder...
////--------now in this we do the same but this will not going to database it will get roles from gateway header
//
//
//@Component
//public class ForwardedAuthenticationFilter
//        extends OncePerRequestFilter {
//
//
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
//    )
//            throws ServletException, IOException {
//
//
//
//        String username =
//                request.getHeader("X-Username");
//
//
//        String roles =
//                request.getHeader("X-Roles");
//
//
//
//        if(username != null &&
//                SecurityContextHolder
//                        .getContext()
//                        .getAuthentication()
//                        == null) {
//
//
//
//            List<SimpleGrantedAuthority> authorities =
//                    Arrays.stream(
//                                    roles.split(",")
//                            )
//                            .map(role ->
//                                    new SimpleGrantedAuthority(
//                                            "ROLE_" + role
//                                    )
//                            )
//                            .toList();
//
//
//
//            Authentication authentication =
//                    new UsernamePasswordAuthenticationToken(
//
//                            username,
//
//                            null,
//
//                            authorities
//
//                    );
//
//
//
//            SecurityContextHolder
//                    .getContext()
//                    .setAuthentication(
//                            authentication
//                    );
//
//        }
//
//
//
//        filterChain.doFilter(
//                request,
//                response
//        );
//
//    }
//
//}
