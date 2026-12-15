package com.rclm.bff.controller;

import org.springframework.http.ResponseEntity;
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

import com.rclm.bff.domain.dto.SignInRequest;
import com.rclm.bff.domain.dto.UserDto;
import com.rclm.bff.domain.dto.ViaCepDto;
import com.rclm.bff.security.SecurityConfig;
import com.rclm.bff.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "user", description = "User auth, manager")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UserController {
  private final UserService userService;

  //////////////////////////////
  // NOTE: Sign In/Up

  @PostMapping("/signup")
  @Operation(summary = "Sign Up", description = "Create a new user.")
  @ApiResponse(responseCode = "200", description = "User created.")
  @ApiResponse(responseCode = "409", description = "User already exists.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<UserDto>
  signUp(@RequestBody UserDto userDto) {
    return(ResponseEntity.ok(userService.signUp(userDto)));
  }

  @PostMapping("/signin")
  @Operation(summary = "Sign In", description = "Authenticate user credentials and create a stateless token.")
  @ApiResponse(responseCode = "200", description = "User Authenticated.")
  @ApiResponse(responseCode = "401", description = "User Invalid Credentials.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public String
  signIn(@RequestBody SignInRequest req) {
    return(userService.signIn(req));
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
  findUserByEmail(@RequestHeader(value = "Authorization", required = false) String token,
                  @RequestParam("email") String email) {
    return(ResponseEntity.ok(userService.findUserByEmail(token, email)));
  }

  @DeleteMapping("/{email}")
  @Operation(summary = "User Delete", description = "Delete User By Email.")
  @ApiResponse(responseCode = "200", description = "User Deleted.")
  @ApiResponse(responseCode = "401", description = "User Unauthorized.")
  @ApiResponse(responseCode = "403", description = "User Not Found.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<Void>
  deleteUserByEmail(@RequestHeader(value = "Authorization", required = false) String token,
                    @PathVariable String email) {
    userService.deleteUserByEmail(token, email);
    return(ResponseEntity.ok().build());
  }

  @PutMapping
  @Operation(summary = "User Update", description = "Update User.")
  @ApiResponse(responseCode = "200", description = "User Updated.")
  @ApiResponse(responseCode = "401", description = "User Unauthorized.")
  @ApiResponse(responseCode = "403", description = "User Not Found.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<UserDto>
  updateUser(@RequestHeader(value = "Authorization", required = false) String token,
             @RequestBody UserDto userDto) {
    return(ResponseEntity.ok(userService.updateUser(token, userDto)));
  }

  //////////////////////////////
  // NOTE: User Address

  @GetMapping("/address/{cep}")
  public ResponseEntity<ViaCepDto>
  findCepAddress(@PathVariable("cep") String cep) {
    return(ResponseEntity.ok(userService.findCepAddress(cep)));
  }
}
