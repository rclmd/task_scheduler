package com.rclm.user.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenService {
  private final String secretKey = "sua-chave-secreta-super-segura-que-deve-ser-bem-longa";

  //////////////////////////////
  // NOTE: Token Generation

  public String
  generateToken(String username) {
    return(Jwts.builder()
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 1000*60*60))
        .signWith(Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
        .compact());
  }

  //////////////////////////////
  // NOTE: Token Parsing

  public Claims
  claimsFromToken(String token) {
    return(Jwts.parser()
        .setSigningKey(Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)))
        .build()
        .parseClaimsJws(token)
        .getBody());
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
