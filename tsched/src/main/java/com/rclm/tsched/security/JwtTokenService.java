package com.rclm.tsched.security;

import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenService {
  private final String secretKey = "c3VhLWNoYXZlLXNlY3JldGEtc3VwZXItc2VndXJhLXF1ZS1kZXZlLXNlci1iZW0tbG9uZ2E=";

  //////////////////////////////
  // NOTE: Helper

  private SecretKey
  getSecretKey() {
    return(Keys.hmacShaKeyFor(Base64.getDecoder().decode(secretKey)));
  }

  //////////////////////////////
  // NOTE: Token Parsing

  public Claims
  claimsFromToken(String token) {
    return(Jwts.parser()
        .verifyWith(getSecretKey())
        .build()
        .parseSignedClaims(token)
        .getPayload());
  }

  public String
  usernameFromToken(String token) {
    return(claimsFromToken(token).getSubject());
  }

  //////////////////////////////
  // NOTE: Token Validation

  public boolean
  isTokenExpired(String token) {
    return(claimsFromToken(token).getExpiration().before(new Date()));
  }

  public boolean
  isTokenValid(String token, String username) {
    return(usernameFromToken(token).equals(username) && !isTokenExpired(token));
  }
}
