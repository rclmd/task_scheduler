package com.rclm.user.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rclm.user.dto.SignInRequest;
import com.rclm.user.dto.UserDto;
import com.rclm.user.entity.UserEntity;
import com.rclm.user.exception.ConflictException;
import com.rclm.user.exception.ResourceNotFoundException;
import com.rclm.user.exception.UnauthorizedException;
import com.rclm.user.mapper.UserMapper;
import com.rclm.user.repository.IUserRepository;
import com.rclm.user.security.JwtTokenService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
  private final UserMapper            userMapper;
  private final IUserRepository       userRepository;
  private final PasswordEncoder       passwordEncoder;
  private final JwtTokenService       jwtTokenService;
  private final AuthenticationManager authManager;

  //////////////////////////////
  // NOTE: Sign In/Up

  public UserDto
  signUp(UserDto dto) throws ConflictException {
    if (userRepository.existsByEmail(dto.getEmail())) {
      throw new ConflictException("Email already exists: " + dto.getEmail());
    }
    dto.setPassword(passwordEncoder.encode(dto.getPassword()));
    return(userMapper.dtoFromEntity(userRepository.save(userMapper.entityFromDto(dto))));
  }

  public String
  signIn(SignInRequest req) {
    try {
      Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
      return("Bearer " + jwtTokenService.generateToken(auth.getName()));
    } catch (BadCredentialsException | UsernameNotFoundException | AuthorizationDeniedException e) {
      throw new UnauthorizedException("Invalid username or password.", e.getCause());
    }
  }

  //////////////////////////////
  // NOTE: User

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
  updateUser(UserDto dto, String token) throws ResourceNotFoundException {
    if (dto.getPassword() != null) {
      dto.setPassword(passwordEncoder.encode(dto.getPassword()));
    }
    String email = jwtTokenService.usernameFromToken(token.substring(7));
    UserEntity entity = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found by email: " + email));
    return(userMapper.dtoFromEntity(userRepository.save(userMapper.updateEntity(entity, dto))));
  }
}
