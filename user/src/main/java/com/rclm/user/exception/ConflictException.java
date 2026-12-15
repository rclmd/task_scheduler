package com.rclm.user.exception;

public class ConflictException extends Exception {
  public ConflictException(String message) {
    super(message);
  }

  public ConflictException(String message, Throwable throwable) {
    super(message, throwable);
  }
}
