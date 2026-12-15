package com.rclm.tsched.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.rclm.tsched.client.IUserClient;
import com.rclm.tsched.dto.UserDto;

@Service
public class UserDetailsService {
  @Autowired
  private IUserClient userClient;

  public UserDetails
  loadUserByUsername(String username, String token) {
    UserDto userDto = userClient.findUserByEmail(username, "Bearer " + token);
    return(User.withUsername(userDto.getEmail()).password(userDto.getPassword()).build());
  }
}
