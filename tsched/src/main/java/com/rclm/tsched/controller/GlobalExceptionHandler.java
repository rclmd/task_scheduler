package com.rclm.tsched.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.rclm.tsched.exception.ResourceNotFoundException;
import com.rclm.tsched.exception.UnauthorizedException;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<String>
  handleResourceNotFoundException(ResourceNotFoundException e) {
    return(new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND));
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<String>
  handleUnauthorizedException(UnauthorizedException e) {
    return(new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED));
  }
}
