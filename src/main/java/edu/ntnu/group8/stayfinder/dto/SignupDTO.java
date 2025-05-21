package edu.ntnu.group8.stayfinder.dto;

/**
 * Data that the user will send to sign up, in the form of a JSON object.
 */
public class SignupDTO {
  private final String firstName;
  private final String lastName;
  private final String email;
  private final String password;

  /**
   * Constructs a SignupDTO object with the provided parameters.
   *
   * @param firstName the first name of the user
   * @param lastName  the last name of the user
   * @param email     the email address of the user
   * @param password  the password of the user
   */
  public SignupDTO(String firstName, String lastName, String email, String password) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.password = password;

  }

  /**
   * Gets the first name of the user.
   *
   * @return the first name of the user
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Gets the last name of the user.
   *
   * @return the last name of the user
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Gets the email address of the user.
   *
   * @return the email address of the user
   */
  public String getEmail() {
    return email;
  }

  /**
   * Gets the password of the user.
   *
   * @return the password of the user
   */
  public String getPassword() {
    return password;
  }

}
