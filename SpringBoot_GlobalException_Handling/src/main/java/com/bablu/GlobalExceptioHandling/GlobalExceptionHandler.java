package com.bablu.GlobalExceptioHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bablu.ApiResponse.ApiResponse;
import com.bablu.Model.User;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle custom InvalidAgeException
    @ExceptionHandler(InvalidAgeException.class)
    public ResponseEntity<ApiResponse<User>> handleInvalidAgeException(InvalidAgeException ex) {
        ApiResponse<User> response = new ApiResponse<>(
                ex.getMessage(),   // exception message
                null,             // no data
                HttpStatus.BAD_REQUEST.value(), // proper status code
                false             // status false because it’s an error
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    
    
    //handle cusrom invaideNameException
    
    @ExceptionHandler(InvalideNameException.class)
    public ResponseEntity<ApiResponse<User>> handleUserNameException(InvalideNameException ex)
    {
    	ApiResponse<User> response= 
    	new ApiResponse<User>(ex.getMessage(), null, HttpStatus.BAD_REQUEST.value(), false);
    	
    	return new ResponseEntity<ApiResponse<User>>(response,HttpStatus.BAD_REQUEST);
    	
    	
    	
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    // Handle generic exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGeneralException(Exception ex) {
        ApiResponse<?> response = new ApiResponse<>(
                "Something went wrong: " + ex.getMessage(),
                null,
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                false
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
