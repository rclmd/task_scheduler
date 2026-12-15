package com.rclm.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rclm.user.dto.SignInRequest;
import com.rclm.user.dto.UserDto;
import com.rclm.user.dto.ViaCepDto;
import com.rclm.user.exception.ConflictException;
import com.rclm.user.exception.ResourceNotFoundException;
import com.rclm.user.security.JwtTokenService;
import com.rclm.user.security.SecurityConfig;
import com.rclm.user.service.UserService;
import com.rclm.user.service.ViaCepService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
@Tag(name = "user", description = "User auth, manager")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UserController {
  private final UserService           userService;
  private final ViaCepService         viaCepService;
  private final JwtTokenService       jwtTokenService;
  private final AuthenticationManager authenticationManager;

  //////////////////////////////
  // NOTE: Sign In/Up

  @PostMapping("/signup")
  @Operation(summary = "Sign Up", description = "Create a new user.")
  @ApiResponse(responseCode = "200", description = "User created.")
  @ApiResponse(responseCode = "409", description = "User already exists.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<UserDto>
  signUp(@RequestBody UserDto userDto) throws ConflictException {
    return(ResponseEntity.ok(userService.saveUser(userDto)));
  }

  @PostMapping("/signin")
  @Operation(summary = "Sign In", description = "Authenticate user credentials and create a stateless token.")
  @ApiResponse(responseCode = "200", description = "User Authenticated.")
  @ApiResponse(responseCode = "401", description = "User Invalid Credentials.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public String
  signIn(@RequestBody SignInRequest req) {
    Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
    return("Bearer " + jwtTokenService.generateToken(auth.getName()));
  }

  //////////////////////////////
  // NOTE: User

  @GetMapping
  @Operation(summary = "User Search", description = "Find User By Email.")
  @ApiResponse(responseCode = "200", description = "User Found.")
  @ApiResponse(responseCode = "401", description = "User Unauthorized.")
  @ApiResponse(responseCode = "403", description = "User Not Found.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<UserDto>
  findUserByEmail(@RequestParam("email") String email) throws ResourceNotFoundException {
    return(ResponseEntity.ok(userService.findUserByEmail(email)));
  }

  @DeleteMapping("/{email}")
  @Operation(summary = "User Delete", description = "Delete User By Email.")
  @ApiResponse(responseCode = "200", description = "User Deleted.")
  @ApiResponse(responseCode = "401", description = "User Unauthorized.")
  @ApiResponse(responseCode = "403", description = "User Not Found.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<Void>
  deleteUserByEmail(@PathVariable String email) throws ResourceNotFoundException {
    userService.deleteUserByEmail(email);
    return(ResponseEntity.ok().build());
  }

  @PutMapping
  @Operation(summary = "User Update", description = "Update User.")
  @ApiResponse(responseCode = "200", description = "User Updated.")
  @ApiResponse(responseCode = "401", description = "User Unauthorized.")
  @ApiResponse(responseCode = "403", description = "User Not Found.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<UserDto>
  updateUser(@RequestHeader("Authorization") String token,
             @RequestBody UserDto userDto) throws ResourceNotFoundException {
    return(ResponseEntity.ok(userService.updateUser(userDto, token)));
  }

  //////////////////////////////
  // NOTE: User Address

  @GetMapping("/address/{cep}")
  public ResponseEntity<ViaCepDto>
  findCepAddress(@PathVariable("cep") String cep) {
    return(ResponseEntity.ok(viaCepService.findCepAddress(cep)));
  }
}
