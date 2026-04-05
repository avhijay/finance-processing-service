package com.zorvyn.finance.processing.exception;


import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private  static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse>appException(AppException e , HttpServletRequest request){
        log.warn("An app exception occurred -{}",e.getMessage());
         ErrorResponse response = helper("Internal exception occurred", e.getHttpStatus().value(),request.getRequestURI());
         return new ResponseEntity<>(response,e.getHttpStatus());

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse>methodArgNotValidException(MethodArgumentNotValidException e , HttpServletRequest request){
        log.warn("Method argument not valid -{}",e.getMessage());

        String message = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Validation failed");

        ErrorResponse response = helper(message, HttpStatus.BAD_REQUEST.value(),request.getRequestURI() );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);



    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>exception(Exception e , HttpServletRequest request){
        log.error("Unhandled Internal Exception-{}",e.getMessage());
        ErrorResponse response = helper("An internal server error occurred ", HttpStatus.INTERNAL_SERVER_ERROR.value(),request.getRequestURI() );
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);



    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse>badCredentialsException(BadCredentialsException e , HttpServletRequest request){
        log.warn("Bad Credentials {}",e.getMessage());
        ErrorResponse errorResponse = helper("Invalid Email or password ",HttpStatus.UNAUTHORIZED.value(),   request.getRequestURI());
        return new ResponseEntity<>(errorResponse,HttpStatus.UNAUTHORIZED);
    }




    @ExceptionHandler(TransactionNotFound.class)
    public ResponseEntity<ErrorResponse>TransactionException(TransactionNotFound e , HttpServletRequest request){
        log.warn("Transaction not found  {}",e.getMessage());
        ErrorResponse errorResponse = helper("Transaction not found  ",HttpStatus.NOT_FOUND.value(),   request.getRequestURI());
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    private ErrorResponse helper(String message , int status , String path ) {
        ErrorResponse response = new ErrorResponse();
        response.setMessage(message);
        response.setStatus(status);
        response.setPath(path);
        response.setTimeStamp(LocalDateTime.now());
        return  response;


    }

}
