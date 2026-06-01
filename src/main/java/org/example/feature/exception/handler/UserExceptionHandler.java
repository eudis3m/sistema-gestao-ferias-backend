package org.example.feature.exception.handler;

import org.example.core.exception.ErrorMessage;
import org.example.core.exception.RestApiException;
import org.example.core.exception.RestExceptionMessage;
import org.example.feature.exception.EmailExistsException;
import org.example.feature.exception.EmailNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;

/**
 * User exception handler.
 * <p>
 * Exception message is set here.
 */

@RestControllerAdvice
public class UserExceptionHandler {

    /**
     * Email already exist exception.
     *
     * @param e
     * @return
     */
    @ExceptionHandler(EmailExistsException.class)
    public ResponseEntity<RestExceptionMessage> emailExistsException(RestApiException e) {
        return new ResponseEntity<>(new RestExceptionMessage(
                new Date(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT,
                new ErrorMessage(e.getMessage())
        ), HttpStatus.CONFLICT);
    }

    /**
     * Email not found exception.
     *
     * @param e
     * @return
     */
    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<RestExceptionMessage> emailNotFoundException(RestApiException e) {
        return new ResponseEntity<>(new RestExceptionMessage(
                new Date(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND,
                new ErrorMessage(e.getMessage())
        ), HttpStatus.NOT_FOUND);
    }
}
