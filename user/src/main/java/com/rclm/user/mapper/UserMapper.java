package com.rclm.user.mapper;

import org.springframework.stereotype.Component;

import com.rclm.user.dto.UserDto;
import com.rclm.user.entity.UserEntity;

@Component
public class UserMapper {
  public UserEntity entityFromDto(UserDto userDto) {
    return(UserEntity.builder()
        .email(userDto.getEmail())
        .password(userDto.getPassword())
        .fullname(userDto.getFullname())
        .build());
  }

  public UserDto dtoFromEntity(UserEntity userEntity) {
    return(UserDto.builder()
        .email(userEntity.getEmail())
        .password(userEntity.getPassword())
        .fullname(userEntity.getFullname())
        .build());
  }

  public UserEntity updateEntity(UserEntity userEntity, UserDto userDto) {
    return(UserEntity.builder()
        .email(userDto.getEmail() != null ? userDto.getEmail() : userEntity.getEmail())
        .password(userDto.getPassword() != null ? userDto.getPassword() : userEntity.getPassword())
        .fullname(userDto.getFullname() != null ? userDto.getFullname() : userEntity.getFullname())
        .build());
  }
}
