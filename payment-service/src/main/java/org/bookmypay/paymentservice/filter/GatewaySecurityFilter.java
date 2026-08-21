//package org.bookmypay.paymentservice.filter;
//
////----this approach 2: to stop direct service access.....
////----here from request we are extracting gateway-secret so that we can compare them and check
////----These headers came from my Gateway, not from some random client.
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//public class GatewaySecurityFilter
//        extends OncePerRequestFilter {
//
//
//    @Value("${gateway.secret}")
//    private String gatewaySecret;
//
//
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain chain
//    )
//            throws IOException, ServletException {
//
//
//        String secret =
//                request.getHeader(
//                        "X-Gateway-Secret"
//                );
//
//
//        if(secret == null ||
//                !secret.equals(gatewaySecret))
//        {
//
//            response.setStatus(
//                    HttpServletResponse.SC_FORBIDDEN
//----------------or we can use custom access denied handler----------
//                     throw new AccessDeniedException(
//        "Invalid Gateway Secret"
//            );
//
//            return;
//        }
//
//
//        chain.doFilter(
//                request,
//                response
//        );
//
//    }
//}
