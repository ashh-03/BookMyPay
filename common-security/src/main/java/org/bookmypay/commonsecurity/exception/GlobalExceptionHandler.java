package org.bookmypay.commonsecurity.exception;







import org.bookmypay.commonsecurity.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)

    public ResponseEntity<ErrorResponse>
    handleRuntimeException(

            RuntimeException ex
    ) {

        ErrorResponse error =
                new ErrorResponse(

                        400,

                        ex.getMessage(),

                        LocalDateTime.now()
                );

        return ResponseEntity
                .badRequest()
                .body(error);
    }

//    @ExceptionHandler(BadCredentialsException.class)


}
