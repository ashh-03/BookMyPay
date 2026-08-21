//package org.bookmypay.paymentservice.security;
//
//
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//
//import org.bookmypay.paymentservice.dto.ErrorResponse;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.web.AuthenticationEntryPoint;
//import org.springframework.stereotype.Component;
////import tools.jackson.databind.ObjectMapper;
//
//import java.io.IOException;
//import java.time.LocalDateTime;
//
//@RequiredArgsConstructor
//@Component
//public class JwtAuthenticationEntryPoint
//        implements AuthenticationEntryPoint {
//
//    // otherwise serialization error
//    private final ObjectMapper mapper;
//
//    @Override
//    public void commence(
//
//            HttpServletRequest request,
//
//            HttpServletResponse response,
//
//            AuthenticationException authException
//
//    ) throws IOException {
//
//        ErrorResponse error =
//                new ErrorResponse(
//
//                        401,
//
//                        "Authentication Required",
//
//                        LocalDateTime.now()
//                );
//
//        response.setStatus(
//                HttpServletResponse.SC_UNAUTHORIZED
//        );
//
//        response.setContentType(
//                "application/json"
//        );
//
//        ObjectMapper mapper = new ObjectMapper();
//
//        // otherwise serialization error
////        mapper.findAndRegisterModules();
//
//
//        //----this means---> sent back to postman this part
//        mapper.writeValue(
//                response.getOutputStream(),
//                error
//        );
//    }
//}