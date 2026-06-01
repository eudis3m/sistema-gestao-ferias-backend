package org.example.exception;


import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

    private final String errorCode;
    private final int statusCode;

    // Construtor padrão
    public BusinessException(String message) {
        super(message);
        this.errorCode = "BUSINESS_ERROR";
        this.statusCode = 400;
    }

    // Com código de erro e status HTTP personalizados
    public BusinessException(String message, String errorCode, int statusCode) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = statusCode;
    }

    // Apenas com código de erro (status 400)
    public BusinessException(String message, String errorCode) {
        this(message, errorCode, 400);
    }

    // Com causa raiz
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "BUSINESS_ERROR";
        this.statusCode = 400;
    }
}
