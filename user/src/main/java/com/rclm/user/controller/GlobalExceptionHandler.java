package com.rclm.user.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.rclm.user.dto.ErrorResponse;
import com.rclm.user.exception.ConflictException;
import com.rclm.user.exception.ResourceNotFoundException;
import com.rclm.user.exception.UnauthorizedException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse>
  handleResourceNotFoundException(ResourceNotFoundException e, HttpServletRequest req) {
    HttpStatus status = HttpStatus.NOT_FOUND;
    ErrorResponse res = makeErrorResponse(status.value(), "Not Found", e.getMessage(), req.getRequestURI());
    return(ResponseEntity.status(status).body(res));
  }

  @ExceptionHandler(ConflictException.class)
  public ResponseEntity<ErrorResponse>
  handleConflictException(ConflictException e, HttpServletRequest req) {
    HttpStatus status = HttpStatus.CONFLICT;
    ErrorResponse res = makeErrorResponse(status.value(), "Conflict", e.getMessage(), req.getRequestURI());
    return(ResponseEntity.status(status).body(res));
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<ErrorResponse>
  handleUnauthorizedException(UnauthorizedException e, HttpServletRequest req) {
    HttpStatus status = HttpStatus.UNAUTHORIZED;
    ErrorResponse res = makeErrorResponse(status.value(), "Unauthorized", e.getMessage(), req.getRequestURI());
    return(ResponseEntity.status(status).body(res));
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ErrorResponse>
  handleIllegalArgumentException(IllegalArgumentException e, HttpServletRequest req) {
    HttpStatus status = HttpStatus.BAD_REQUEST;
    ErrorResponse res = makeErrorResponse(status.value(), "Bad Request", e.getMessage(), req.getRequestURI());
    return(ResponseEntity.status(status).body(res));
  }

  private ErrorResponse
  makeErrorResponse(int status, String error, String message, String path) {
    return(ErrorResponse.builder()
        .timestamp(LocalDateTime.now())
        .status(status)
        .error(error)
        .message(message)
        .path(path)
        .build());
  }
}
