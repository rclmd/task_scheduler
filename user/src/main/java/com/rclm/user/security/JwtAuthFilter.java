package com.rclm.user.security;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.rclm.user.dto.ErrorResponse;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
  private final JwtTokenService    jwtTokenService;
  private final UserDetailsService userDetailsService;

  @Override
  public void
  doFilterInternal(HttpServletRequest req,
                   HttpServletResponse res,
                   FilterChain chain) throws ServletException, IOException {
    try {
      final String authHeader = req.getHeader("Authorization");
      if (authHeader != null && authHeader.startsWith("Bearer ")) {
        final String token = authHeader.substring(7);
        final String username = jwtTokenService.usernameFromToken(token);
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
          UserDetails userDetails = userDetailsService.loadUserByUsername(username);
          if (jwtTokenService.isTokenValid(token, username)) {
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authToken);
          }
        }
      }
      chain.doFilter(req, res);
    } catch (ExpiredJwtException e) {
      res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      res.setContentType("application/json");
      res.getWriter().write(stringFromErrorResponseBuild(
            HttpStatus.UNAUTHORIZED.value(),
            e.getMessage(),
            "Token expired.",
            req.getRequestURI()));
    }
  }

  private String
  stringFromErrorResponseBuild(int status, String error, String message, String path) {
    ErrorResponse res = ErrorResponse.builder()
      .timestamp(LocalDateTime.now())
      .status(status)
      .error(error)
      .message(message)
      .path(path)
      .build();
    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new JavaTimeModule());
    mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    try {
      return(mapper.writeValueAsString(res));
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }
  }
}
