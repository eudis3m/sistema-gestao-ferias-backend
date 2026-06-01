package org.example.core.exception.global;

import org.example.core.exception.RestApiException;

public class PatchOperationNotSupported extends RestApiException {

    public PatchOperationNotSupported(String s) {
        super(s);
    }

    public PatchOperationNotSupported(String s, Throwable throwable) {
        super(s, throwable);
    }
}
