package com.example.PAYG.ExceptionalHandler;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(DeviceNotFound.class)
    public ResponseEntity<String> DeviceNotFound(DeviceNotFound ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(CustomerNotFound.class)
    public ResponseEntity<String> CustomerNotFound(CustomerNotFound ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> Exception(Exception e){
        return new ResponseEntity<>("Something went wrong "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
