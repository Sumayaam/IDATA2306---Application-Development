package edu.ntnu.group8.stayfinder.dto;

/**
 * Data that the user will send to sign up, in the form of a JSON object.
 */

public class SignupDTO {

  private final String firstName;
  private final String lastName;
  private final String email;
  private final String password;

    public SignupDTO(String firstName, String lastName, String email, String password) {
      this.firstName = firstName;
      this.lastName = lastName;
      this.email = email;
      this.password = password;

    }

    public String getFirstName() {
      return firstName;
    }

  public String getLastName() {
    return lastName;
  }

  public String getEmail() {
    return email;
  }

  public String getPassword() {
    return password;
  }

}
