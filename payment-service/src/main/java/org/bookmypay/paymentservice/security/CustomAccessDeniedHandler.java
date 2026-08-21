//package org.bookmypay.paymentservice.security;
//
//
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import org.bookmypay.paymentservice.dto.ErrorResponse;
//import org.springframework.security.access.AccessDeniedException;
//import org.springframework.security.web.access.AccessDeniedHandler;
//import org.springframework.stereotype.Component;
//
////import tools.jackson.databind.ObjectMapper;
//
//import java.io.IOException;
//import java.time.LocalDateTime;
//
//@Component
//public class CustomAccessDeniedHandler
//        implements AccessDeniedHandler {
//
//    @Override
//    public void handle(
//
//            HttpServletRequest request,
//
//            HttpServletResponse response,
//
//            AccessDeniedException accessDeniedException
//
//    ) throws IOException {
//
//        ErrorResponse error =
//                new ErrorResponse(
//
//                        403,
//
//                        "Access Denied",
//
//                        LocalDateTime.now()
//                );
//
//        response.setStatus(
//                HttpServletResponse.SC_FORBIDDEN
//        );
//
//        response.setContentType(
//                "application/json"
//        );
//
//        ObjectMapper mapper =
//                new ObjectMapper();
//
//        mapper.writeValue(
//                response.getOutputStream(),
//                error
//        );
//    }
//}