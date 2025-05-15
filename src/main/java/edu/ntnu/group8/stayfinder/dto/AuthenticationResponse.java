package edu.ntnu.group8.stayfinder.dto;


/**
 * Data Transfer Object (DTO) for the authentication response.
 */
public class AuthenticationResponse {
  private final String jwt;

  /**
   * Default constructor.
   *
   * @param jwt the JWT token
   */
  public AuthenticationResponse(String jwt) {
    this.jwt = jwt;
  }

  public String getJwt() {
    return jwt;
  }
}
