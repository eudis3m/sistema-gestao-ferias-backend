package org.example.feature.exception.handler;

import org.example.core.exception.ErrorMessage;
import org.example.core.exception.RestApiException;
import org.example.core.exception.RestExceptionMessage;
import org.example.feature.exception.PrivilegeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;

@RestControllerAdvice
public class PrivilegeExceptionHandler {

    @ExceptionHandler(PrivilegeNotFoundException.class)
    public ResponseEntity<RestExceptionMessage> privilegeNotFoundException(RestApiException e) {
        return new ResponseEntity<>(new RestExceptionMessage(
                new Date(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND,
                new ErrorMessage(e.getMessage())
        ), HttpStatus.NOT_FOUND);
    }
}
