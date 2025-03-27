package edu.ntnu.group8.stayfinder.dto;

import edu.ntnu.group8.stayfinder.security.JwtUtil;

public class AuthenticationResponse {
  private final String jwt;

  public AuthenticationResponse(String jwt) {
    this.jwt = jwt;
  }

  public String getJwt() {
    return jwt;
  }
}
