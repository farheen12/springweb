package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.advices;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(NoSuchElementException exception){
     ApiError apiError=ApiError.builder().status(HttpStatus.NOT_FOUND).message();
    }
}
