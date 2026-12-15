package com.rclm.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.rclm.user.exception.ConflictException;
import com.rclm.user.exception.ResourceNotFoundException;
import com.rclm.user.exception.UnauthorizedException;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<String>
  handleResourceNotFoundException(ResourceNotFoundException e) {
    return(new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND));
  }

  @ExceptionHandler(ConflictException.class)
  public ResponseEntity<String>
  handleConflictException(ConflictException e) {
    return(new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT));
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<String>
  handleUnauthorizedException(UnauthorizedException e) {
    return(new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED));
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<String>
  handleUnauthorizedException(IllegalArgumentException e) {
    return(new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST));
  }
}
