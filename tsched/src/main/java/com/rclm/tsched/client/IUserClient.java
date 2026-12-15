package com.rclm.tsched.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.rclm.tsched.dto.UserDto;

@FeignClient(name = "user-client", url = "${clients.user-api.url}")
public interface IUserClient {
  @GetMapping("/v1/users")
  UserDto findUserByEmail(
    @RequestParam("email") String email,
    @RequestHeader("Authorization") String token
  );
}
