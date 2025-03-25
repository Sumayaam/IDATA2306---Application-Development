package edu.ntnu.group8.stayfinder.authentication;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

  @Value("${jwt.secret}")
  private String secret;

  @Value("${jwt.expiration}")
  private long expiration;

  /**
   * Get the key for signing the JWT.
   *
   * @return The signing key.
   */
  private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(secret.getBytes());
  }

  /**
   * Generate a JWT token.
   *
   * @param username Username to generate token for.
   * @param role Role of the user.
   *
   * @return The generated token.
   */
  public String generateToken(String username, String role) {
    return Jwts.builder()
      .setSubject(username)
      .claim("role", role)
      .setIssuedAt(new Date())
      .setExpiration(new Date(System.currentTimeMillis() + expiration))
      .signWith(getSigningKey(), SignatureAlgorithm.HS256)
      .compact();
  }

  /**
   * Extract the claims from a JWT token.
   *
   * @param token The token to extract claims from.
   *
   * @return The claims extracted from the token.
   */
  public Claims extractClaims(String token) {
    return Jwts.parserBuilder()
      .setSigningKey(getSigningKey())
      .build()
      .parseClaimsJws(token)
      .getBody();
  }

  /**
   * Check if a token is valid.
   *
   * @param token The token to check.
   *
   * @return True if the token is valid, false otherwise.
   */
  public boolean isTokenValid(String token) {
    try {
      return extractClaims(token).getExpiration().after(new Date());
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Extract the username from a token.
   *
   * @param token The token to extract the username from.
   *
   * @return The username extracted from the token.
   */
  public String extractUsername(String token) {
    return extractClaims(token).getSubject();
  }

  /**
   * Extract the role from a token.
   *
   * @param token The token to extract the role from.
   *
   * @return The role extracted from the token.
   */
  public String extractUserRole(String token) {
    return extractClaims(token).get("role", String.class);
  }
}
