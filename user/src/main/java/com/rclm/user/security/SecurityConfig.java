package com.rclm.user.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import lombok.AllArgsConstructor;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
@SecurityScheme(name = SecurityConfig.SECURITY_SCHEME,
                type = SecuritySchemeType.HTTP,
                bearerFormat = "JWT",
                scheme = "bearer")
public class SecurityConfig {
  public static final String SECURITY_SCHEME = "bearerAuth";

  private final JwtTokenService    jwtTokenService;
  private final UserDetailsService userDetailsService;

  @Bean
  public SecurityFilterChain
  securityFilterChain(HttpSecurity http) throws Exception {
    http
      .csrf(AbstractHttpConfigurer::disable)
      .authorizeHttpRequests(authorize -> authorize
          .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
          .requestMatchers(HttpMethod.POST, "/v1/users/signup").permitAll()
          .requestMatchers(HttpMethod.POST, "/v1/users/signin").permitAll()
          .requestMatchers(HttpMethod.GET, "/v1/users/address/**").permitAll()
          .requestMatchers("/v1/users/**").authenticated()
          .anyRequest().authenticated())
      .sessionManagement(session -> session
          .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .addFilterBefore(new JwtAuthFilter(jwtTokenService, userDetailsService), UsernamePasswordAuthenticationFilter.class);
    return(http.build());
  }

  @Bean
  public PasswordEncoder
  passwordEncoder() {
    return(new BCryptPasswordEncoder());
  }

  @Bean
  public AuthenticationManager
  authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
    return(authenticationConfiguration.getAuthenticationManager());
  }
}
