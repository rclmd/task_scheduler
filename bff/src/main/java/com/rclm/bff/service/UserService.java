package com.rclm.bff.service;

import org.springframework.stereotype.Service;

import com.rclm.bff.client.IUserClient;
import com.rclm.bff.domain.dto.UserDto;
import com.rclm.bff.domain.dto.SignInRequest;
import com.rclm.bff.domain.dto.ViaCepDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
  private final IUserClient userClient;

  public UserDto
  signUp(UserDto userDto) {
    return(userClient.signUp(userDto));
  }

  public String
  signIn(SignInRequest req) {
    return(userClient.signIn(req));
  }

  public UserDto
  findUserByEmail(String token, String email) {
    return(userClient.findUserByEmail(token, email));
  }

  public void
  deleteUserByEmail(String token, String email) {
    userClient.deleteUserByEmail(token, email);
  }

  public UserDto
  updateUser(String token, UserDto userDto) {
    return(userClient.updateUser(token, userDto));
  }

  public ViaCepDto
  findCepAddress(String cep) {
    return(userClient.findCepAddress(cep));
  }
}
