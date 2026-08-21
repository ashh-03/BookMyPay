package org.bookmypay.movieservice.exception;




import jakarta.persistence.PessimisticLockException;
import org.bookmypay.commonsecurity.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


//------------optimistic-locking exception-----------------
    //----this exception come when .save fails....
    @ExceptionHandler(
            BookingConflictException.class
    )
    public ResponseEntity<ErrorResponse>
    handleBookingConflict(
            BookingConflictException ex
    ){


        ErrorResponse response =
                new ErrorResponse(

                        //HttpStatus.CONFLICT.value()
                        //or
                        409,

                        ex.getMessage(),

                        LocalDateTime.now()

                );


        return new ResponseEntity<>(
                response,
                HttpStatus.CONFLICT
        );

    }


//---------------this exception come if @version fails
    @ExceptionHandler(
            ObjectOptimisticLockingFailureException.class
    )
    public ResponseEntity<ErrorResponse>
    handleOptimisticLock(
            ObjectOptimisticLockingFailureException ex
    ){


        ErrorResponse response =
                new ErrorResponse(

                        //HttpStatus.CONFLICT.value()
                        //or
                        409,

                        "Someone booked the seats before you. Please refresh and try again.",

                        LocalDateTime.now()

                );


        return new ResponseEntity<>(
                response,
                HttpStatus.CONFLICT
        );

    }

//------------------Pesimistic-locking exception----------------------]
    //----this comes when @lock fails
    @ExceptionHandler(
            PessimisticLockException.class
    )
    public ResponseEntity<ErrorResponse> handlePessimisticLock(
            PessimisticLockException ex
    ){

        ErrorResponse response =
                new ErrorResponse(

                        //HttpStatus.CONFLICT.value()
                        //or
                        409,

                        "Booking is currently processing. Please try again.",

                        LocalDateTime.now()

                );

        return new ResponseEntity<>(
                response,
                HttpStatus.CONFLICT);


    }


//    seat lock exception...

    @ExceptionHandler(SeatAlreadyBookedException.class)
    public ResponseEntity<ErrorResponse>
    handleSeatLockConflict(
            SeatAlreadyBookedException ex
    ){


        ErrorResponse response =
                new ErrorResponse(

                        //HttpStatus.CONFLICT.value()
                        //or
                        409,

                        ex.getMessage(),

                        LocalDateTime.now()

                );


        return new ResponseEntity<>(
                response,
                HttpStatus.CONFLICT
        );

    }

}
