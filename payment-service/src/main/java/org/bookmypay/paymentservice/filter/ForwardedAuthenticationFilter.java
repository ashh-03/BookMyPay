//package org.bookmypay.paymentservice.filter;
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
////-------now with this we can provide role and service can validate according to the role
//
//
//@Component
//public class ForwardedAuthenticationFilter
//        extends OncePerRequestFilter {
//
//         private final CustomAccessDeniedHandler accessDeniedHandler;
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
//        String permissions =
//        request.getHeader("X-Permissions");

//------------------method-1------------------

//                  if(username == null || roles == null ||
//                                         permissions == null){
//
//
//                  accessDeniedHandler.handle(
//                             request, response,
//                             new AccessDeniedException(
//                "Missing gateway headers"));
//                            return;
//                    }
//
//
//
//            if(SecurityContextHolder
//            .getContext()
//            .getAuthentication()
//            == null){
//
//
//List<SimpleGrantedAuthority> authorities =
//        Stream.concat(
//                        Arrays.stream(roles.split(",")),
//                        Arrays.stream(permissions.split(","))
//                )
//                .map(String::trim)
//                .filter(s -> !s.isBlank())
//                .map(SimpleGrantedAuthority::new)
//                .toList();
//
//
//
//Authentication authentication =
//        new UsernamePasswordAuthenticationToken(
//                username,
//                null,
//                authorities
//        );
//
//
//        SecurityContextHolder
//                .getContext()
//                .setAuthentication(authentication);
//
//    }


//----------------------method-2---------------------------------------------
//        if(username != null && roles!=null && permissions != null &&
//                SecurityContextHolder
//                        .getContext()
//                        .getAuthentication()
//                        == null) {


//
//
//----------------------this when we are sure we will recieve permission or role
//         List<SimpleGrantedAuthority> authorities =
//                      Stream.concat(
//
//                        Arrays.stream(roles.split(",")),
//
//                        Arrays.stream(permissions.split(","))
//
//                )
//                  .map(String::trim)
//                .map(SimpleGrantedAuthority::new)
//                .toList();


//-----------------------------or---------(defensive approach)-------------------
//------------if using this then set set condtion to this..
//                  if(username != null  &&
//                        SecurityContextHolder
//                        .getContext()
//                        .getAuthentication()
//                        == null)
//---------------------------------------------------------------
//        Stream<String> roleStream =
//        roles == null ? Stream.empty() : Arrays.stream(roles.split(","));
//
//        Stream<String> permissionStream =
//        permissions == null ? Stream.empty() : Arrays.stream(permissions.split(","));
//
//         List<SimpleGrantedAuthority> authorities =
//        Stream.concat(roleStream, permissionStream)
//                .map(String::trim)
//                .filter(s -> !s.isBlank())
//                .map(SimpleGrantedAuthority::new)
//                .toList();

//-------------------------------------------------------------------------------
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
//-----------------------------------------------------------------------
//
//        filterChain.doFilter(
//                request,
//                response
//        );

//-----there is no else block because if role or permission is missing..
//-----then security config will validate..is request come from user/admin..and found nothing(401 unauthorized)
//-----if that url mapping with authority then..same...nothing found (401 unauthorised)
//
//    }
//
//}
