package com.rclm.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rclm.user.dto.UserDto;
import com.rclm.user.entity.UserEntity;
import com.rclm.user.exception.ConflictException;
import com.rclm.user.exception.ResourceNotFoundException;
import com.rclm.user.mapper.UserMapper;
import com.rclm.user.repository.IUserRepository;
import com.rclm.user.security.JwtTokenService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
  private final IUserRepository userRepository;
  private final UserMapper      userMapper;
  private final PasswordEncoder passwordEncoder;
  private final JwtTokenService jwtTokenService;

  public UserDto
  saveUser(UserDto userDto) throws ConflictException {
    if (userRepository.existsByEmail(userDto.getEmail())) {
      throw new ConflictException("Email already exists: " + userDto.getEmail());
    }
    userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
    return(userMapper.dtoFromEntity(userRepository.save(userMapper.entityFromDto(userDto))));
  }

  public UserDto
  findUserByEmail(String email) throws ResourceNotFoundException {
    return(userMapper.dtoFromEntity(userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found by email: " + email))));
  }

  @Transactional
  public void
  deleteUserByEmail(String email) throws ResourceNotFoundException {
    UserEntity userEntity = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found by email: " + email));
    userRepository.delete(userEntity);
  }

  @Transactional
  public UserDto
  updateUser(UserDto userDto, String token) throws ResourceNotFoundException {
    if (userDto.getPassword() != null) {
      userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
    }
    String email = jwtTokenService.usernameFromToken(token.substring(7));
    UserEntity userEntity = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found by email: " + email));
    return(userMapper.dtoFromEntity(userRepository.save(userMapper.updateUser(userEntity, userDto))));
  }
}
