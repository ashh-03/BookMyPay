//package org.bookmypay.paymentservice.filter;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import org.bookmypay.paymentservice.context.UserContext;
//import org.bookmypay.paymentservice.context.UserContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.Arrays;
//
//
////-------this automatically creates UserContext from headers
////-------It converts request data into a Java object(UserContext)
//@Component
//public class UserContextFilter extends OncePerRequestFilter {
//
//
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain chain
//    ) throws ServletException, IOException {
//
//
//        String userId =
//                request.getHeader("X-User-Id");
//
//        String username =
//                request.getHeader("X-Username");
//
//        String roles =
//                request.getHeader("X-Roles");

//           String permission=
//                  request.getHeader("X-Permissions");
//
//
//        try {
//
//            if(userId != null){
//
//                UserContext context =
//                        new UserContext(
//                                Long.parseLong(userId),
//                                username,
//                                Arrays.asList(
//                                        roles.split(",")),
//                                  Arrays.asList(
//                                          permission.split(","))
//                        );
//
//
//                UserContextHolder.set(context);
//            }
//
//
//            chain.doFilter(request,response);
//
//        }
//        finally {
//
//            UserContextHolder.clear();
//
//        }
//
//    }
//}
