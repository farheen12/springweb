package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.advices;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ApiError {
    private HttpStatus status;
    private String message;
    //errorfile
}
