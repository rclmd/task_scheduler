package com.rclm.bff.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.rclm.bff.domain.dto.SignInRequest;
import com.rclm.bff.domain.dto.UserDto;
import com.rclm.bff.domain.dto.ViaCepDto;

@FeignClient(name = "user-client", url = "${client.user.url}")
public interface IUserClient {
  @PostMapping("/signup")
  UserDto signUp(@RequestBody UserDto userDto);

  @PostMapping("/signin")
  String signIn(@RequestBody SignInRequest req);

  @GetMapping
  UserDto findUserByEmail(
      @RequestHeader("Authorization") String token,
      @RequestParam("email")          String email
  );

  @DeleteMapping("/{email}")
  void deleteUserByEmail(
      @RequestHeader("Authorization") String token,
      @PathVariable                   String email
  );

  @PutMapping
  UserDto updateUser(
      @RequestHeader("Authorization") String token,
      @RequestBody                    UserDto userDto
  );

  @GetMapping("/address/{cep}")
  ViaCepDto findCepAddress(@PathVariable("cep") String cep);
}
