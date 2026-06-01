package org.example.core.exception.handler;

import org.example.core.exception.ErrorMessage;
import org.example.core.exception.RestApiException;
import org.example.core.exception.RestExceptionMessage;
import org.example.core.exception.global.PatchOperationNotSupported;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;

/**
 * Global exceptions handler.
 * <p>
 * Exception message is set here instead of passing it through constructor.
 */

@RestControllerAdvice
public class GlobalRestControllerAdvice {

    /**
     * Patch operation not supported exception.
     *
     * @param e
     * @return
     */
    @ExceptionHandler(PatchOperationNotSupported.class)
    public ResponseEntity<RestExceptionMessage> patchOperationNotSupported(RestApiException e) {
        return new ResponseEntity<>(new RestExceptionMessage(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST,
                new ErrorMessage(e.getMessage())
        ), HttpStatus.BAD_REQUEST);
    }
}
