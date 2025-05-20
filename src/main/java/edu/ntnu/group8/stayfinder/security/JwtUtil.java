package edu.ntnu.group8.stayfinder.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

/**
 * Utility class for handling JWT (JSON Web Token) operations.
 * This class provides methods to generate, validate, and extract information from JWT tokens.
 */
@Component
public class JwtUtil {
  @Value("${jwt.secret}")
  private String jwtSecretKey;

  private static final String ROLE_KEY = "roles";

  /**
   * Generate a JWT token for an authenticated user.
   *
   * @param userDetails Object containing user details
   * @return JWT token string
   */
  public String generateToken(UserDetails userDetails) {
    final long timeNow = System.currentTimeMillis();
    final long millisecondsInHour = 60 * 60 * 1000;
    final long timeAfterOneHour = timeNow + millisecondsInHour;

    AccessUserDetails customUserDetails = (AccessUserDetails) userDetails;

    return Jwts.builder()
      .setSubject(customUserDetails.getUsername())
      .claim("user_id", customUserDetails.getUserId())
      .claim(ROLE_KEY, customUserDetails.getAuthorities())
      .setIssuedAt(new Date(timeNow))
      .setExpiration(new Date(timeAfterOneHour))
      .signWith(getSigningKey())
      .compact();
  }

  /**
   * Get the signing key for JWT.
   *
   * @return SecretKey for signing
   */
  private SecretKey getSigningKey() {
    byte[] keyBytes = jwtSecretKey.getBytes(StandardCharsets.UTF_8);
    return new SecretKeySpec(keyBytes, 0, keyBytes.length, "HmacSHA256");
  }

  /**
   * Find username from a JWT token.
   *
   * @param token JWT token
   * @return Username
   */
  public String extractUsername(String token) throws JwtException {
    return extractClaim(token, Claims::getSubject);
  }

  /**
   * Check if a token is valid for a given user.
   *
   * @param token       Token to validate
   * @param userDetails Object containing user details
   * @return True if the token matches the current user and is still valid
   */
  public boolean validateToken(String token, UserDetails userDetails) throws JwtException {
    final String username = extractUsername(token);
    return userDetails != null
      && username.equals(userDetails.getUsername())
      && !isTokenExpired(token);
  }


  /**
   * Extract the expiration date from the JWT token.
   *
   * @param token JWT token to extract from
   *
   * @return the expiration of the token
   */
  private Date extractExpiration(String token) {
    return extractClaim(token, Claims::getExpiration);
  }

  /**
   * Extract a specific claim from the JWT token.
   *
   * @param token          JWT token
   * @param claimsResolver Function to resolve the claim
   * @param <T>           Type of the claim
   *
   * @return The resolved claim
   */
  private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
  }

  /**
   * Extract all claims from the JWT token.
   *
   * @param token JWT token
   *
   * @return All claims in the token
   */
  private Claims extractAllClaims(String token) {
    return Jwts.parserBuilder().setSigningKey(getSigningKey()).build()
           .parseClaimsJws(token).getBody();
  }

  /**
   * Check if the token is expired.
   *
   * @param token JWT token
   *
   * @return True if the token is expired
   */
  private Boolean isTokenExpired(String token) {
    return extractExpiration(token).before(new Date());
  }
}
