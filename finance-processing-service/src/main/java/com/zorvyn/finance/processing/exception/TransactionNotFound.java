package com.zorvyn.finance.processing.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class TransactionNotFound extends RuntimeException {
    private final HttpStatus status;

    public TransactionNotFound(String message , HttpStatus status) {
        super(message);
        this.status=status;


    }


}
