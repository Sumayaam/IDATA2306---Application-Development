package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class UpdateUserDetails {
  private String firstName;
  private String lastName;
  private String email;

  /**
   * Default constructor.
   */
  public UpdateUserDetails() {
  }

  /**
   * Constructor with parameters.
   *
   * @param firstName first name of the user
   * @param lastName last name of the user
   * @param email email of the user
   */
  public UpdateUserDetails(String firstName, String lastName, String email) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
