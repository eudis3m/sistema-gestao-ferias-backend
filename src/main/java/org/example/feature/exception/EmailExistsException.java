package org.example.feature.exception;

import org.example.core.exception.RestApiException;

public class EmailExistsException extends RestApiException {

    public EmailExistsException(String s) {
        super(s);
    }

    public EmailExistsException(String s, Throwable throwable) {
        super(s, throwable);
    }
}
