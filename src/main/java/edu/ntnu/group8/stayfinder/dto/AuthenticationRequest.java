package edu.ntnu.group8.stayfinder.dto;


/**
 * Data that the user will send to log in.
 */
public class AuthenticationRequest {
  private String email;
  private String password;

  public AuthenticationRequest() {
  }

  public AuthenticationRequest(String email, String password) {
    this.email = email;
    this.password = password;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
