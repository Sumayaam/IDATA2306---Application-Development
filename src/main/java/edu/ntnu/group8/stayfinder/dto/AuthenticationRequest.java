package edu.ntnu.group8.stayfinder.dto;


/**
 * Data that the user will send in the login request.
 */
public class AuthenticationRequest {
  private String email;
  private String password;

  public AuthenticationRequest() {
  }

  public AuthenticationRequest(String username, String password) {
    this.email = username;
    this.password = password;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String username) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
