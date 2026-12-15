package com.rclm.bff.client;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import com.rclm.bff.exception.BusinessException;
import com.rclm.bff.exception.ConflictException;
import com.rclm.bff.exception.IllegalArgumentException;
import com.rclm.bff.exception.ResourceNotFoundException;
import com.rclm.bff.exception.UnauthorizedException;

import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {
  @Override
  public Exception
  decode(String methodKey, Response response) {
    String error = "[ERROR] " + messageFromResponse(response);
    switch (response.status()) {
      case 409:
        return(new ConflictException(error));
      case 403:
        return(new ResourceNotFoundException(error));
      case 401:
        return(new UnauthorizedException(error));
      case 400:
        return(new IllegalArgumentException(error));
      default:
        return(new BusinessException(error));
    }
  }

  private String
  messageFromResponse(Response response) {
    try {
      if (Objects.isNull(response.body())) return("");
      return(new String(response.body().asInputStream().readAllBytes(), StandardCharsets.UTF_8));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
